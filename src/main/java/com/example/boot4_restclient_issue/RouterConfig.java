package com.example.boot4_restclient_issue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RouterConfig {

    @Bean
    RestClient asusRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl("http://localhost:8080")
                .defaultHeader("X-Requested-With", "XMLHttpRequest")
                .build();
    }
}
