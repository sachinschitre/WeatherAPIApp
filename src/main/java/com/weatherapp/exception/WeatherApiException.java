package com.weatherapp.exception;

/**
 * Custom exception for weather API related errors.
 * Thrown when both primary and fallback weather APIs fail.
 */
public class WeatherApiException extends RuntimeException {

    public WeatherApiException(String message) {
        super(message);
    }

    public WeatherApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
