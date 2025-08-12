# Weather API App

A Spring Boot microservice that fetches weather updates for **Thane, India** every **2 minutes** from the Yahoo Weather API with automatic fallback to OpenWeatherMap API.

## Features

- **Scheduled Weather Updates**: Automatically fetches weather data every 2 minutes
- **Primary API**: Yahoo Weather API via RapidAPI
- **Fallback API**: OpenWeatherMap API (automatic fallback if Yahoo API fails)
- **REST Endpoint**: GET `/api/weather` to retrieve latest weather data
- **Error Handling**: Comprehensive error handling with fallback mechanisms
- **Logging**: Detailed console output for each weather update

## Technology Stack

- **Java 17+**
- **Spring Boot 3.2.0**
- **Maven**
- **WebClient** (non-blocking HTTP calls)
- **Spring Scheduling**

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- RapidAPI account (for Yahoo Weather API)
- OpenWeatherMap account (for fallback API)

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd WeatherAPIApp
```

### 2. Configure API Keys

Edit `src/main/resources/application.properties` and replace the placeholder values:

```properties
# Yahoo Weather API Configuration
yahoo.api.key=YOUR_ACTUAL_RAPIDAPI_KEY
openweather.api.key=YOUR_ACTUAL_OPENWEATHERMAP_KEY
```

#### Getting API Keys:

**RapidAPI (Yahoo Weather):**
1. Sign up at [RapidAPI](https://rapidapi.com/)
2. Subscribe to [Yahoo Weather API](https://rapidapi.com/apimaster/api/yahoo-weather5/)
3. Copy your API key

**OpenWeatherMap:**
1. Sign up at [OpenWeatherMap](https://openweathermap.org/)
2. Get your free API key
3. Copy the API key

### 3. Build the Project

```bash
mvn clean compile
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will start on port 8080.

## API Endpoints

### GET /api/weather

Retrieves the latest weather data for Thane, India.

**Response Example:**
```json
{
  "temperature": 29.0,
  "condition": "Mostly Cloudy",
  "humidity": 78,
  "windSpeed": 12.0,
  "lastUpdated": "2025-08-12 12:00:00",
  "source": "Yahoo",
  "location": "Thane, India"
}
```

**Response Codes:**
- `200 OK`: Weather data available
- `204 No Content`: No weather data available yet

## Console Output

The application logs weather updates every 2 minutes:

**Successful Yahoo API call:**
```
[2025-08-12 12:00:00] Source: Yahoo | Thane, India Weather: 29°C, Mostly Cloudy, Humidity: 78%, Wind: 12 km/h
```

**Fallback to OpenWeatherMap:**
```
[2025-08-12 12:00:00] Source: OpenWeatherMap | Thane, India Weather: 30°C, Clear Sky, Humidity: 72%, Wind: 8 km/h
```

## Project Structure

```
src/
├── main/
│   ├── java/com/weatherapp/
│   │   ├── controller/          # REST endpoints
│   │   ├── service/             # Business logic
│   │   │   └── impl/           # Service implementations
│   │   ├── model/              # Data models
│   │   ├── config/             # Configuration beans
│   │   ├── exception/          # Custom exceptions
│   │   └── WeatherApiApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/weatherapp/
        ├── controller/          # Controller tests
        └── service/             # Service tests
```

## Configuration Properties

| Property | Description | Default Value |
|----------|-------------|---------------|
| `yahoo.api.url` | Yahoo Weather API endpoint | Yahoo Weather API URL |
| `yahoo.api.key` | RapidAPI key for Yahoo Weather | YOUR_RAPIDAPI_KEY |
| `yahoo.api.host` | RapidAPI host for Yahoo Weather | yahoo-weather5.p.rapidapi.com |
| `openweather.api.url` | OpenWeatherMap API endpoint | OpenWeatherMap API URL |
| `openweather.api.key` | OpenWeatherMap API key | YOUR_OPENWEATHERMAP_KEY |
| `schedule.interval.ms` | Weather fetch interval in milliseconds | 120000 (2 minutes) |
| `server.port` | Application server port | 8080 |

## Testing

Run the unit tests:

```bash
mvn test
```

## Monitoring

The application automatically fetches weather data every 2 minutes. You can monitor:

1. **Console logs** for weather updates and errors
2. **REST endpoint** `/api/weather` for current data
3. **Application metrics** (if enabled)

## Error Handling

- **Yahoo API Failure**: Automatically falls back to OpenWeatherMap API
- **Both APIs Failure**: Logs error and throws `WeatherApiException`
- **Network Issues**: Retries with fallback API
- **Invalid Responses**: Logs warnings and continues operation

## Production Considerations

1. **API Rate Limits**: Be aware of RapidAPI and OpenWeatherMap rate limits
2. **Error Monitoring**: Implement proper error monitoring and alerting
3. **Health Checks**: Add health check endpoints
4. **Metrics**: Integrate with monitoring systems
5. **Security**: Secure API keys and endpoints
6. **Scaling**: Consider horizontal scaling for high availability

## Troubleshooting

### Common Issues:

1. **API Key Errors**: Verify your API keys are correct
2. **Network Issues**: Check internet connectivity
3. **Port Conflicts**: Ensure port 8080 is available
4. **Java Version**: Ensure Java 17+ is installed

### Debug Mode:

Enable debug logging by adding to `application.properties`:
```properties
logging.level.com.weatherapp=DEBUG
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please create an issue in the repository.
