package com.algaworks.algacomments.comment.api.controller;

import com.algaworks.algacomments.comment.api.model.CommentInput;
import com.algaworks.algacomments.comment.api.model.CommentOutput;
import com.algaworks.algacomments.comment.domain.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentOutput create(@RequestBody @Valid CommentInput input){
      return service.createComment(input);
    }

    @GetMapping("{id}")
    public CommentOutput getOne(@PathVariable UUID id){
        return service.getCommentById(id);
    }

    @GetMapping
    public Page<CommentOutput> search(@PageableDefault Pageable page){
        return service.search(page);
    }

}
