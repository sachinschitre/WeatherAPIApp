#!/bin/bash

echo "🌤️  Weather API App - Spring Boot Microservice"
echo "================================================"
echo ""
echo "This application fetches weather updates for Thane, India every 2 minutes"
echo "from Yahoo Weather API with fallback to OpenWeatherMap API."
echo ""
echo "📋 Prerequisites:"
echo "  - Java 17+ installed"
echo "  - Maven 3.6+ installed"
echo "  - API keys configured in application.properties"
echo ""
echo "🔑 Before running, make sure to:"
echo "  1. Get your RapidAPI key for Yahoo Weather"
echo "  2. Get your OpenWeatherMap API key"
echo "  3. Update src/main/resources/application.properties with your keys"
echo ""
echo "🚀 Starting the application..."
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17+ first."
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java version $JAVA_VERSION detected. Java 17+ is required."
    exit 1
fi

echo "✅ Java $JAVA_VERSION detected"

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven 3.6+ first."
    exit 1
fi

echo "✅ Maven detected"

# Build the project
echo ""
echo "🔨 Building the project..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    echo ""
    echo "🌐 Starting the application on http://localhost:8080"
    echo "📡 Weather endpoint: http://localhost:8080/api/weather"
    echo "⏰ Weather updates will be fetched every 2 minutes"
    echo ""
    echo "Press Ctrl+C to stop the application"
    echo ""
    
    # Run the application
    mvn spring-boot:run
else
    echo "❌ Build failed. Please check the errors above."
    exit 1
fi
