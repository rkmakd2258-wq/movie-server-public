package com.rkmakd2258.movie_server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient movieWebClient(){
        return WebClient.builder()
                .baseUrl("http://www.kobis.or.kr")
                .build();
    }

//    WebClient naverWebClient(){
//
//    }
//
//    WebClient kakaoWebClient(){
//
//    }
}