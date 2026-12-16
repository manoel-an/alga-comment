package com.algaworks.algacomments.comment.api.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ModerationInput {

    private String text;
    private UUID commentId;
}
