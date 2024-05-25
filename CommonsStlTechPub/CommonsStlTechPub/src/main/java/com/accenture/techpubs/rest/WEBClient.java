package com.accenture.techpubs.rest;

import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * Using webClinet with spring-boot versions 2.* instead of RestTemplate.
 */
public class WEBClient<T> {

    private final WebClient webClient;

    public WEBClient(){
        this.webClient = WebClient.create();
    }
    public Mono<T> post(String url, T requestBody){
        return webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(requestBody))
                .retrieve()
                .bodyToMono((Class<T>) requestBody.getClass());
    }

    public Mono<T> get(String url, Class<T> responseType){
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(responseType);
    }

    public Mono<T> put(String url, T requestBody){
        return webClient.put()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(requestBody))
                .retrieve()
                .bodyToMono((Class<T>) requestBody.getClass());
    }

}
