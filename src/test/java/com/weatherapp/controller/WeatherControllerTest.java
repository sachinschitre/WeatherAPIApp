package com.weatherapp.controller;

import com.weatherapp.model.Weather;
import com.weatherapp.service.WeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for WeatherController.
 * Tests the REST endpoint behavior with mocked dependencies.
 */
class WeatherControllerTest {

    @Mock
    private WeatherService weatherService;

    @InjectMocks
    private WeatherController weatherController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getCurrentWeather_WhenWeatherAvailable_ReturnsOkWithWeather() {
        // Arrange
        Weather mockWeather = new Weather(29.0, "Mostly Cloudy", 78, 12.0, 
                                        LocalDateTime.now(), "Yahoo", "Thane, India");
        when(weatherService.getLatestWeather()).thenReturn(mockWeather);

        // Act
        ResponseEntity<Weather> response = weatherController.getCurrentWeather();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(mockWeather, response.getBody());
        verify(weatherService, times(1)).getLatestWeather();
    }

    @Test
    void getCurrentWeather_WhenNoWeatherAvailable_ReturnsNoContent() {
        // Arrange
        when(weatherService.getLatestWeather()).thenReturn(null);

        // Act
        ResponseEntity<Weather> response = weatherController.getCurrentWeather();

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(weatherService, times(1)).getLatestWeather();
    }
}
