package com.algaworks.algacomments.comment.api.client;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RestClientFactory {

    private final RestClient.Builder builder;

    public RestClient moderateRestClient() {
        return builder.baseUrl("http://localhost:8081")
                .requestFactory(genereateClientHttpRequestFactory())
                .defaultStatusHandler(HttpStatusCode::isError, (HttpRequest request, ClientHttpResponse response) -> {
                    throw new CommentClientBadGatewayException();
                })
                .build();
    }

    private ClientHttpRequestFactory genereateClientHttpRequestFactory() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofSeconds(5));
        factory.setConnectTimeout(Duration.ofSeconds(3));
        return factory;
    }
}
