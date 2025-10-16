# Java Test Intermediate

A Spring Boot application for managing car statistics and information.

## Prerequisites

- Java 17 or higher
- Maven 3.6.3 or higher
- H2 Database (embedded)

## Technologies Used

- Spring Boot 3.3.5
- Spring Data JPA
- H2 Database
- Lombok
- SpringDoc OpenAPI 2.6.0 (for API documentation)
- JUnit & Mockito (for testing)

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd JavaTestIntermediate
```

### 2. Build the Application

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

Once the application is running, you can access the following:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Documentation**: http://localhost:8080/v3/api-docs

## Database

The application uses an embedded H2 database with the following configuration:
- **Console**: http://localhost:8080/h2-console
- **JDBC URL**: jdbc:h2:mem:testdb
- **Username**: sa
- **Password**: (leave empty)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/solutions/fluidity/JavaTestIntermediate/
│   │       ├── controller/      # REST controllers
│   │       ├── model/           # JPA entities
│   │       ├── repository/      # Data access layer
│   │       ├── service/         # Business logic
│   │       ├── dto/             # Data Transfer Objects
│   │       ├── exceptions/      # Custom exceptions
│   │       └── JavaTestIntermediateApplication.java
│   └── resources/
│       ├── application.properties
│       └── data.sql             # Initial data
└── test/                       # Test files
```

## Testing

## Code Coverage with JaCoCo

This project uses JaCoCo for code coverage reporting. After running the tests, you can find the coverage report in the `target/site/jacoco/` directory.

### Viewing the Report

1. **HTML Report**: 
   - Run the tests with coverage: `mvn clean test`
   - Open `target/site/jacoco/index.html` in your web browser

2. **Command Line**:
   - Run `mvn jacoco:report` to generate the report without running tests
   - The console will show the coverage summary

### Coverage Configuration
- The following are excluded from coverage:
  - Main application class
  - Default case in ValidationUtil
- Minimum instruction coverage is set to 80%

## Testing

Run all tests:

```bash
mvn test
```

## API Endpoints

### Car Management

- `GET /api/cars` - Get all cars
- `GET /api/cars/{id}` - Get car by ID
- `POST /api/cars` - Create a new car
- `PUT /api/cars/{id}` - Update a car
- `DELETE /api/cars/{id}` - Delete a car

### Car Statistics

- `GET /api/cars/stats` - Get car statistics