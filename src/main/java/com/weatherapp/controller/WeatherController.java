package com.weatherapp.controller;

import com.weatherapp.model.Weather;
import com.weatherapp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for weather-related endpoints.
 * Provides access to current weather data for Thane, India.
 */
@RestController
@RequestMapping("/api")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    /**
     * GET endpoint to retrieve the latest weather data.
     * Returns the most recently fetched weather information.
     *
     * @return ResponseEntity containing Weather object or error message
     */
    @GetMapping("/weather")
    public ResponseEntity<Weather> getCurrentWeather() {
        Weather weather = weatherService.getLatestWeather();
        
        if (weather == null) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(weather);
    }
}
