package com.example.portfolio.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FyersConfig {

    @Value("${fyers.access.token}")
    public String accessToken;

    @Value("${fyers.base.url}")
    public String baseUrl;

    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
