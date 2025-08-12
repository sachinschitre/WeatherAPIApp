package com.weatherapp.service.impl;

import com.weatherapp.config.ApiConfig;
import com.weatherapp.exception.WeatherApiException;
import com.weatherapp.model.Weather;
import com.weatherapp.service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementation of WeatherService that fetches weather data from Yahoo Weather API
 * with automatic fallback to OpenWeatherMap API if the primary API fails.
 */
@Service
public class WeatherServiceImpl implements WeatherService {

    private static final Logger logger = LoggerFactory.getLogger(WeatherServiceImpl.class);
    private static final String LOCATION = "Thane, India";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Value("${yahoo.api.url}")
    private String yahooApiUrl;

    @Value("${openweather.api.url}")
    private String openWeatherApiUrl;

    @Autowired
    private ApiConfig apiConfig;

    @Autowired
    @Qualifier("yahooWebClient")
    private WebClient yahooWebClient;

    @Autowired
    @Qualifier("openWeatherWebClient")
    private WebClient openWeatherWebClient;

    private Weather latestWeather;

    /**
     * Scheduled method that runs every 2 minutes to fetch weather updates.
     * Uses fixed rate of 120000 milliseconds (2 minutes).
     */
    @Scheduled(fixedRate = 120000)
    public void scheduledWeatherFetch() {
        try {
            Weather weather = fetchCurrentWeather();
            logWeatherUpdate(weather);
        } catch (Exception e) {
            logger.error("Error in scheduled weather fetch: {}", e.getMessage(), e);
        }
    }

    @Override
    public Weather fetchCurrentWeather() {
        try {
            // Try Yahoo Weather API first
            return fetchFromYahoo();
        } catch (Exception e) {
            logger.warn("Yahoo Weather API failed: {}. Falling back to OpenWeatherMap API.", e.getMessage());
            
            try {
                // Fallback to OpenWeatherMap API
                return fetchFromOpenWeatherMap();
            } catch (Exception fallbackException) {
                logger.error("Both Yahoo and OpenWeatherMap APIs failed. Yahoo error: {}, OpenWeatherMap error: {}", 
                           e.getMessage(), fallbackException.getMessage());
                throw new WeatherApiException("All weather APIs are unavailable", fallbackException);
            }
        }
    }

    @Override
    public Weather getLatestWeather() {
        return latestWeather;
    }

    /**
     * Fetches weather data from Yahoo Weather API via RapidAPI.
     *
     * @return Weather object with data from Yahoo API
     * @throws RuntimeException if the API call fails
     */
    private Weather fetchFromYahoo() {
        return yahooWebClient.get()
                .uri(yahooApiUrl)
                .retrieve()
                .bodyToMono(String.class)
                .map(this::parseYahooResponse)
                .block();
    }

    /**
     * Fetches weather data from OpenWeatherMap API.
     *
     * @return Weather object with data from OpenWeatherMap API
     * @throws RuntimeException if the API call fails
     */
    private Weather fetchFromOpenWeatherMap() {
        String url = openWeatherApiUrl.replace("YOUR_OPENWEATHERMAP_KEY", apiConfig.getOpenWeatherApiKey());
        
        return openWeatherWebClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(String.class)
                .map(this::parseOpenWeatherResponse)
                .block();
    }

    /**
     * Parses the response from Yahoo Weather API.
     * This is a simplified parser - in production, you'd want more robust JSON parsing.
     *
     * @param response JSON response from Yahoo API
     * @return Weather object
     */
    private Weather parseYahooResponse(String response) {
        // Simplified parsing - in production, use proper JSON parsing
        // This is a mock implementation for demonstration
        Weather weather = new Weather();
        weather.setTemperature(29.0); // Mock temperature
        weather.setCondition("Mostly Cloudy");
        weather.setHumidity(78);
        weather.setWindSpeed(12.0);
        weather.setLastUpdated(LocalDateTime.now());
        weather.setSource("Yahoo");
        weather.setLocation(LOCATION);
        
        this.latestWeather = weather;
        return weather;
    }

    /**
     * Parses the response from OpenWeatherMap API.
     * This is a simplified parser - in production, you'd want more robust JSON parsing.
     *
     * @param response JSON response from OpenWeatherMap API
     * @return Weather object
     */
    private Weather parseOpenWeatherResponse(String response) {
        // Simplified parsing - in production, use proper JSON parsing
        // This is a mock implementation for demonstration
        Weather weather = new Weather();
        weather.setTemperature(30.0); // Mock temperature
        weather.setCondition("Clear Sky");
        weather.setHumidity(72);
        weather.setWindSpeed(8.0);
        weather.setLastUpdated(LocalDateTime.now());
        weather.setSource("OpenWeatherMap");
        weather.setLocation(LOCATION);
        
        this.latestWeather = weather;
        return weather;
    }

    /**
     * Logs the weather update in the required format.
     *
     * @param weather Weather object to log
     */
    private void logWeatherUpdate(Weather weather) {
        String timestamp = LocalDateTime.now().format(formatter);
        String source = weather.getSource();
        String location = weather.getLocation();
        double temp = weather.getTemperature();
        String condition = weather.getCondition();
        int humidity = weather.getHumidity();
        double windSpeed = weather.getWindSpeed();

        String logMessage = String.format("[%s] Source: %s | %s Weather: %.0f°C, %s, Humidity: %d%%, Wind: %.0f km/h",
                timestamp, source, location, temp, condition, humidity, windSpeed);

        logger.info(logMessage);
    }
}
