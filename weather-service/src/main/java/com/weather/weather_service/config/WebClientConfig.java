package com.weather.weather_service.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient openMeteoClient() {
//        return WebClient.builder().baseUrl("https://geocoding-api.open-meteo.com/v1").build();
        return WebClient.builder().build();
    }
}
