# Public Library Application

## Overview
This is a test application for a MongoDB-backed public library application built with Spring Boot. The application provides a REST API for managing library resources including books, patrons, and lending operations.

## Technology Stack
- **Framework**: Spring Boot 4.0.2
- **Database**: MongoDB
- **API Documentation**: Swagger/OpenAPI 3.0
- **Language**: Java 21
- **Build Tool**: Gradle

## Getting Started

### Prerequisites
- Java 21+
- MongoDB running locally on `mongodb://localhost:27017/library`
- Gradle 9.3.0+

### Running the Application
```bash
./gradlew bootRun
```

The application will start on port 8081.

## API Documentation

Access the Swagger UI to explore and test the API endpoints:

**Swagger URL**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

You can also access the OpenAPI JSON specification at:
- [http://localhost:8081/v3/api-docs](http://localhost:8081/v3/api-docs)

## Project Structure
- `src/main/java/com/hollowsoft/publicLibrary/` - Application source code
  - `LibraryApplication.java` - Main Spring Boot application class
  - `controller/` - REST controllers for API endpoints
  - `repository/` - MongoDB repository interfaces
  - `model/` - Domain models for library entities
- `src/main/resources/` - Application configuration files
- `build.gradle.kts` - Gradle build configuration

## Building
```bash
./gradlew clean build
```

## Testing
```bash
./gradlew test
```

## Notes
- This is a test/development application
- Swagger endpoints are enabled by default
- MongoDB connection is required for the application to run
