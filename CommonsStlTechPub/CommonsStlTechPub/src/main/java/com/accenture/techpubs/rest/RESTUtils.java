package com.accenture.techpubs.rest;

import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Log4j2
public class RESTUtils<T> {

    private static final String THE_CALL_TO_TERMINATED_SUCCESSFULLY = "The call to {} terminated successfully";

    public void post(String url, T body){
        try {
            WEBClient<T> webClient = new WEBClient<>();
            webClient.post(url, body)
                     .subscribe(response -> log.info(THE_CALL_TO_TERMINATED_SUCCESSFULLY, url),
                                error -> {
                                    if(error instanceof WebClientResponseException) {
                                        WebClientResponseException webClientError = (WebClientResponseException) error;
                                        if(webClientError.getStatusCode().equals(HttpStatus.OK)){
                                            log.info(THE_CALL_TO_TERMINATED_SUCCESSFULLY, url);
                                        } else {
                                            log.error("HTTP Response Code: {}, there is an error: {}", webClientError.getStatusCode(), error.getMessage());
                                        }
                                    }else {
                                        log.error("Generic Error on post api call: {}", error.getMessage());
                                    }
                                }
                     );
        } catch (Exception ex){
            log.error("Error during post api method");
        }
    }

    public void get(String url, Class<T> responseType) {
        try {
            WEBClient<T> webClient = new WEBClient<>();
            webClient.get(url, responseType).subscribe(response -> log.info(THE_CALL_TO_TERMINATED_SUCCESSFULLY, url),
                    error -> log.error("The error is: ", error));
        } catch (Exception ex){
            log.error("Error during get api method");
        }
    }
    public void put(String url, T body) {
        try {
            WEBClient<T> webClient = new WEBClient<>();
            webClient.put(url, body).subscribe(response -> log.info(THE_CALL_TO_TERMINATED_SUCCESSFULLY, url),
                    error -> log.error("The error is: ", error));
        } catch (Exception ex){
            log.error("Error during put api method");
        }
    }
}
