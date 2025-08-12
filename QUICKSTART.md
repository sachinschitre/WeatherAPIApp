# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### 1. Prerequisites Check
```bash
# Check Java version (must be 17+)
java -version

# Check Maven version (must be 3.6+)
mvn -version
```

### 2. Get API Keys

**RapidAPI (Yahoo Weather):**
- Sign up at [RapidAPI](https://rapidapi.com/)
- Subscribe to [Yahoo Weather API](https://rapidapi.com/apimaster/api/yahoo-weather5/)
- Copy your API key

**OpenWeatherMap:**
- Sign up at [OpenWeatherMap](https://openweathermap.org/)
- Get your free API key
- Copy the API key

### 3. Configure API Keys
Edit `src/main/resources/application.properties`:
```properties
yahoo.api.key=YOUR_ACTUAL_RAPIDAPI_KEY
openweather.api.key=YOUR_ACTUAL_OPENWEATHERMAP_KEY
```

### 4. Run the Application

**Option A: Using the demo script**
```bash
./run-demo.sh
```

**Option B: Manual commands**
```bash
# Build the project
mvn clean compile

# Run the application
mvn spring-boot:run
```

### 5. Test the Application

**Check the weather endpoint:**
```bash
curl http://localhost:8080/api/weather
```

**Monitor console output:**
The application will automatically fetch weather every 2 minutes and log updates like:
```
[2025-08-12 12:00:00] Source: Yahoo | Thane, India Weather: 29°C, Mostly Cloudy, Humidity: 78%, Wind: 12 km/h
```

## 📁 Project Structure
```
WeatherAPIApp/
├── src/main/java/com/weatherapp/
│   ├── controller/          # REST endpoints
│   ├── service/             # Business logic
│   ├── model/              # Data models
│   ├── config/             # Configuration
│   └── exception/          # Error handling
├── src/main/resources/
│   └── application.properties
├── pom.xml                 # Maven dependencies
├── README.md              # Full documentation
└── run-demo.sh            # Quick start script
```

## 🔧 Configuration Options

| Property | Description | Default |
|----------|-------------|---------|
| `schedule.interval.ms` | Weather fetch interval | 120000 (2 min) |
| `server.port` | Application port | 8080 |

## 🧪 Testing
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=WeatherControllerTest
```

## 🚨 Troubleshooting

**Common Issues:**
1. **Port 8080 in use**: Change `server.port` in `application.properties`
2. **API key errors**: Verify your keys are correct
3. **Java version**: Ensure Java 17+ is installed
4. **Maven issues**: Run `mvn clean` and try again

**Need Help?**
- Check the full [README.md](README.md) for detailed documentation
- Review console logs for error messages
- Ensure all dependencies are properly configured

## 🎯 What Happens Next?

Once running, the application will:
- ✅ Start on port 8080
- ✅ Fetch weather every 2 minutes
- ✅ Log updates to console
- ✅ Provide REST endpoint at `/api/weather`
- ✅ Automatically fallback to OpenWeatherMap if Yahoo fails

**Happy Weather Monitoring! 🌤️**
