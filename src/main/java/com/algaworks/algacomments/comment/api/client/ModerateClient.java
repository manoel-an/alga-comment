package com.algaworks.algacomments.comment.api.client;

import com.algaworks.algacomments.comment.api.model.ModerationInput;
import com.algaworks.algacomments.comment.api.model.ModerationOutput;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

@HttpExchange("api/moderate")
public interface ModerateClient {

    @PostExchange
    ModerationOutput moderate(@RequestBody ModerationInput input);
}
