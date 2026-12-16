package com.algaworks.algacomments.comment.domain.service;

import com.algaworks.algacomments.comment.api.client.ModerateClient;
import com.algaworks.algacomments.comment.api.model.CommentInput;
import com.algaworks.algacomments.comment.api.model.CommentOutput;
import com.algaworks.algacomments.comment.api.model.ModerationInput;
import com.algaworks.algacomments.comment.api.model.ModerationOutput;
import com.algaworks.algacomments.comment.domain.model.Comment;
import com.algaworks.algacomments.comment.domain.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository repository;

    private final ModerateClient moderateClient;

    public CommentOutput createComment(CommentInput input) {

        Comment comment = mapInput(input);

        ModerationInput moderationInput = ModerationInput.builder()
                .text(comment.getText())
                .commentId(comment.getId())
                .build();

        ModerationOutput moderationOutput = this.moderateClient.moderate(moderationInput);

        if (Boolean.FALSE.equals(moderationOutput.getApproved())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, moderationOutput.getReason());
        }

        Comment commentSaved = this.repository.saveAndFlush(comment);

        return mapOutput(commentSaved);
    }

    public Page<CommentOutput> search(@PageableDefault Pageable page) {
        return this.repository.findAll(page).map(this::mapOutput);
    }

    public CommentOutput getCommentById(UUID id) {
        Comment comment = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return mapOutput(comment);
    }

    private Comment mapInput(CommentInput input) {
        return Comment.builder()
                .id(UUID.randomUUID())
                .author(input.getAuthor())
                .text(input.getText())
                .createdAt(OffsetDateTime.now())
                .build();
    }

    private CommentOutput mapOutput(Comment commentSaved) {
        return CommentOutput.builder()
                .id(commentSaved.getId())
                .text(commentSaved.getText())
                .author(commentSaved.getAuthor())
                .createAt(commentSaved.getCreatedAt())
                .build();
    }
}
