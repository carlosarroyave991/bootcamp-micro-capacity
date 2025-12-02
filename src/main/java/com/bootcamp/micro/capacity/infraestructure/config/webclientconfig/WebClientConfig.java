package com.bootcamp.micro.capacity.infraestructure.config.webclientconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${technology.service.url}")
    private String technologyServiceUrl;
    
    private final SendTokenWebClient sendTokenWebClient;
    
    public WebClientConfig(SendTokenWebClient sendTokenWebClient) {
        this.sendTokenWebClient = sendTokenWebClient;
    }

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder
                .baseUrl(technologyServiceUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .filter(sendTokenWebClient.authHeaderFilter())
                .build();
    }
}