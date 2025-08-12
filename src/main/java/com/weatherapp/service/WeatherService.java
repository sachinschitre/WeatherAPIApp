package com.weatherapp.service;

import com.weatherapp.model.Weather;

/**
 * Service interface for fetching weather data.
 * Defines methods for retrieving current weather information from various APIs.
 */
public interface WeatherService {

    /**
     * Fetches current weather data for Thane, India.
     * Attempts Yahoo Weather API first, falls back to OpenWeatherMap if needed.
     *
     * @return Weather object containing current weather conditions
     * @throws WeatherApiException if both APIs fail
     */
    Weather fetchCurrentWeather();

    /**
     * Gets the most recently fetched weather data.
     *
     * @return Weather object with the latest data, or null if no data available
     */
    Weather getLatestWeather();
}
