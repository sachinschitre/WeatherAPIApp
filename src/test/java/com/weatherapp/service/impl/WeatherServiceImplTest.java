package com.weatherapp.service.impl;

import com.weatherapp.model.Weather;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for WeatherServiceImpl.
 * Tests the weather fetching logic and basic functionality.
 */
class WeatherServiceImplTest {

    private WeatherServiceImpl weatherService;

    @BeforeEach
    void setUp() {
        weatherService = new WeatherServiceImpl();
    }

    @Test
    void getLatestWeather_WhenNoWeatherFetched_ReturnsNull() {
        // Act
        Weather result = weatherService.getLatestWeather();

        // Assert
        assertNull(result);
    }

    @Test
    void weatherObjectCreation_WithValidData_WorksCorrectly() {
        // Arrange
        Weather weather = new Weather(29.0, "Mostly Cloudy", 78, 12.0, 
                                    java.time.LocalDateTime.now(), "Yahoo", "Thane, India");

        // Assert
        assertNotNull(weather);
        assertEquals(29.0, weather.getTemperature());
        assertEquals("Mostly Cloudy", weather.getCondition());
        assertEquals(78, weather.getHumidity());
        assertEquals(12.0, weather.getWindSpeed());
        assertEquals("Yahoo", weather.getSource());
        assertEquals("Thane, India", weather.getLocation());
    }

    @Test
    void weatherObjectSetters_UpdateValuesCorrectly() {
        // Arrange
        Weather weather = new Weather();

        // Act
        weather.setTemperature(30.0);
        weather.setCondition("Clear Sky");
        weather.setHumidity(75);
        weather.setWindSpeed(10.0);
        weather.setSource("OpenWeatherMap");
        weather.setLocation("Thane, India");

        // Assert
        assertEquals(30.0, weather.getTemperature());
        assertEquals("Clear Sky", weather.getCondition());
        assertEquals(75, weather.getHumidity());
        assertEquals(10.0, weather.getWindSpeed());
        assertEquals("OpenWeatherMap", weather.getSource());
        assertEquals("Thane, India", weather.getLocation());
    }

    @Test
    void weatherToString_ReturnsFormattedString() {
        // Arrange
        Weather weather = new Weather(25.0, "Sunny", 60, 5.0, 
                                    java.time.LocalDateTime.now(), "Yahoo", "Thane, India");

        // Act
        String result = weather.toString();

        // Assert
        assertNotNull(result);
        assertTrue(result.contains("25.0°C"));
        assertTrue(result.contains("Sunny"));
        assertTrue(result.contains("60%"));
        assertTrue(result.contains("5.0 km/h"));
        assertTrue(result.contains("Yahoo"));
        assertTrue(result.contains("Thane, India"));
    }
}
