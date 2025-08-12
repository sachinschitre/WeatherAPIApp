package com.weatherapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

/**
 * Weather data model representing current weather conditions for Thane, India.
 * Contains temperature, condition, humidity, wind speed, and metadata.
 */
public class Weather {
    
    private double temperature;
    private String condition;
    private int humidity;
    private double windSpeed;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastUpdated;
    
    private String source;
    private String location;

    // Default constructor
    public Weather() {}

    // Parameterized constructor
    public Weather(double temperature, String condition, int humidity, 
                   double windSpeed, LocalDateTime lastUpdated, String source, String location) {
        this.temperature = temperature;
        this.condition = condition;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.lastUpdated = lastUpdated;
        this.source = source;
        this.location = location;
    }

    // Getters and Setters
    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return String.format("Weather{temperature=%.1f°C, condition='%s', humidity=%d%%, windSpeed=%.1f km/h, lastUpdated=%s, source='%s', location='%s'}", 
                           temperature, condition, humidity, windSpeed, lastUpdated, source, location);
    }
}
