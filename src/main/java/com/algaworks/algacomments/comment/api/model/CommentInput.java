package com.algaworks.algacomments.comment.api.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CommentInput {

    @NotBlank(message = "É necessário o preenchimento do comentário")
    private String text;
    private String author;
}
