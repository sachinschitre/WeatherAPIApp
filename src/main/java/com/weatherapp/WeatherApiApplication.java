package com.weatherapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main Spring Boot application class for the Weather API microservice.
 * This service fetches weather updates for Thane, India every 2 minutes
 * from Yahoo Weather API with fallback to OpenWeatherMap API.
 */
@SpringBootApplication
@EnableScheduling
public class WeatherApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(WeatherApiApplication.class, args);
    }
}
