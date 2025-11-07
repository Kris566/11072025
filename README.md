# Patient Registration System

A Spring Boot REST API service that enables secure user registration for healthcare applications with comprehensive validation, security, and error handling.

## Features

- **User Registration** with name, email, password, and terms acceptance
- **Email Uniqueness Validation** to prevent duplicate registrations
- **Password Security** using BCrypt encryption with salt
- **Input Validation** with comprehensive business rules
- **Standardized Error Handling** with actionable error messages
- **Stateless Architecture** suitable for horizontal scaling
- **H2 In-Memory Database** for development and testing

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** for authentication and password encryption
- **Spring Data JPA** for database operations
- **H2 Database** (in-memory)
- **Maven** for dependency management
- **Lombok** for reducing boilerplate code

## Project Structure

```
patient-registration/
├── src/main/java/com/healthcare/registration/
│   ├── RegistrationApplication.java          # Spring Boot entry point
│   ├── config/
│   │   └── SecurityConfig.java               # Security configuration
│   ├── controller/
│   │   └── RegistrationController.java       # REST endpoints
│   ├── service/
│   │   ├── RegistrationService.java          # Core business logic
│   │   └── PasswordEncryptionService.java    # Password encryption
│   ├── repository/
│   │   └── UserRepository.java               # Database operations
│   ├── model/
│   │   └── User.java                         # JPA entity
│   ├── dto/
│   │   ├── RegistrationRequest.java          # Input DTO
│   │   ├── RegistrationResponse.java         # Success response
│   │   └── ErrorResponse.java                # Error response
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java       # Exception handling
│   │   ├── EmailAlreadyExistsException.java  # Custom exception
│   │   └── ValidationException.java          # Custom exception
│   └── util/
│       └── ValidationUtils.java              # Validation utilities
└── src/main/resources/
    ├── application.properties                # Application configuration
    └── logback-spring.xml                    # Logging configuration
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Build and Run

1. Clone the repository:
```bash
git clone https://github.com/Kris566/11072025.git
cd 11072025
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. User Registration

**Endpoint:** `POST /api/v1/auth/register`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "Password123",
  "termsAccepted": true
}
```

**Validation Rules:**
- **Name**: Required, max 50 characters, letters and spaces only
- **Email**: Required, valid email format, max 100 characters
- **Password**: Required, 8-20 characters, must include letters and numbers
- **Terms Accepted**: Required, must be true

**Success Response (201 Created):**
```json
{
  "messageId": "M-01",
  "subject": "Registration Successful",
  "message": "Your account has been created successfully.",
  "button": "Log in now",
  "timestamp": "2025-11-07T05:00:00",
  "userData": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com"
  }
}
```

**Error Response - Validation Error (400 Bad Request):**
```json
{
  "messageId": "E-01",
  "subject": "Validation Error",
  "message": "Please fill in all required fields or correct invalid data.",
  "button": "Retry",
  "timestamp": "2025-11-07T05:00:00",
  "details": [
    "Name is required.",
    "Invalid email format.",
    "Password must meet complexity requirements."
  ]
}
```

**Error Response - Email Already Registered (409 Conflict):**
```json
{
  "messageId": "E-02",
  "subject": "Email Already Registered",
  "message": "This email is already registered. Please use a different email or log in.",
  "button": "Retry",
  "timestamp": "2025-11-07T05:00:00"
}
```

### 2. Health Check

**Endpoint:** `GET /api/v1/auth/health`

**Response (200 OK):**
```
Registration Service is running
```

## Testing with cURL

### Successful Registration
```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "password": "Password123",
    "termsAccepted": true
  }'
```

### Validation Error Example
```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "",
    "email": "invalid-email",
    "password": "short",
    "termsAccepted": false
  }'
```

### Health Check
```bash
curl http://localhost:8080/api/v1/auth/health
```

## Database Access

The application uses an H2 in-memory database. You can access the H2 console at:

**URL:** `http://localhost:8080/h2-console`

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:registrationdb`
- Username: `sa`
- Password: (leave empty)

## System Messages

| ID   | Subject                  | Content                                                                                      | Button    |
|------|--------------------------|----------------------------------------------------------------------------------------------|-----------|
| M-01 | Registration Successful  | Your account has been created successfully.                                                  | Log in now|
| E-01 | Validation Error         | Please fill in all required fields or correct invalid data.                                  | Retry     |
| E-02 | Email Already Registered | This email is already registered. Please use a different email or log in.                    | Retry     |
| E-00 | Internal Server Error    | An unexpected error occurred. Please try again later.                                        | Retry     |

## Security Features

- **BCrypt Password Encryption**: Passwords are hashed using BCrypt with salt
- **Stateless Sessions**: No server-side sessions, JWT-ready architecture
- **CORS Enabled**: Configured for cross-origin requests
- **CSRF Disabled**: Suitable for stateless REST APIs
- **Public Registration Endpoint**: `/api/v1/auth/**` endpoints are publicly accessible

## Logging

Logs are written to:
- **Console**: Real-time output during development
- **File**: `logs/registration-service.log` with daily rotation (30-day retention)

Log levels:
- Application code: INFO
- Spring Web: INFO
- Hibernate SQL: DEBUG

## Configuration

Key configuration properties in `application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:h2:mem:registrationdb
spring.jpa.hibernate.ddl-auto=create-drop

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## User Scenarios

### Scenario 1: Successful Registration
1. User navigates to the Registration Screen
2. System displays the registration form with required fields
3. User fills in Name, Email, Password, and agrees to Terms & Conditions
4. System validates the input data
5. User clicks Submit
6. System creates the user account and displays a success message

### Scenario 2: Invalid Data
1. User enters invalid data in one or more fields
2. System displays the appropriate validation error messages

### Scenario 3: Email Already Registered
1. User attempts to register with an already registered email
2. System displays "Email already registered" error message

## Development

### Running Tests
```bash
mvn test
```

### Building JAR
```bash
mvn clean package
```

The executable JAR will be created at `target/patient-registration-1.0.0.jar`

### Running the JAR
```bash
java -jar target/patient-registration-1.0.0.jar
```

## License

This project is part of a healthcare application system.

## Contact

For questions or support, please contact the development team.
