package com.weatherapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration class for API-related beans and properties.
 * Configures WebClient instances for Yahoo Weather and OpenWeatherMap APIs.
 */
@Configuration
public class ApiConfig {

    @Value("${yahoo.api.key}")
    private String yahooApiKey;

    @Value("${yahoo.api.host}")
    private String yahooApiHost;

    @Value("${openweather.api.key}")
    private String openWeatherApiKey;

    /**
     * Creates WebClient bean for Yahoo Weather API calls.
     * Includes required headers for RapidAPI authentication.
     */
    @Bean("yahooWebClient")
    public WebClient yahooWebClient() {
        return WebClient.builder()
                .defaultHeader("X-RapidAPI-Key", yahooApiKey)
                .defaultHeader("X-RapidAPI-Host", yahooApiHost)
                .build();
    }

    /**
     * Creates WebClient bean for OpenWeatherMap API calls.
     */
    @Bean("openWeatherWebClient")
    public WebClient openWeatherWebClient() {
        return WebClient.builder().build();
    }

    // Getters for configuration values
    public String getYahooApiKey() {
        return yahooApiKey;
    }

    public String getYahooApiHost() {
        return yahooApiHost;
    }

    public String getOpenWeatherApiKey() {
        return openWeatherApiKey;
    }
}
