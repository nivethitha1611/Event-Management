# Event Management System with QR Check-in

A comprehensive Event Management application built with **Spring Boot 3.x**, **JPA/Hibernate**, and **MySQL** featuring QR code-based attendee check-in functionality.

## Features

- ✅ **Event Management**: Create and manage events with capacity limits
- ✅ **Registration System**: Attendee registration with email validation
- ✅ **QR Code Check-in**: Unique QR tokens for each registration
- ✅ **Capacity Control**: Automatic capacity checking to prevent overbooking
- ✅ **Race Condition Safety**: Pessimistic locking for concurrent check-ins
- ✅ **Comprehensive Exception Handling**: Global error handling with proper HTTP status codes
- ✅ **Input Validation**: Jakarta Bean Validation for all DTOs

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.1
- **Database**: MySQL 8.x
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Validation**: Jakarta Bean Validation

## Project Structure

```
com.example.eventmgmt
├── controller/          # REST API endpoints
├── dto/                 # Data Transfer Objects
├── entity/              # JPA entities
├── exception/           # Custom exceptions & global handler
├── repository/          # Spring Data JPA repositories
├── service/             # Business logic layer
│   └── impl/           # Service implementations
├── util/                # Utility classes
└── EventMgmtApplication.java
```

## Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE eventdb;
```

2. Update `application.properties` with your MySQL credentials:
```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

## Running the Application

1. **Build the project**:
```bash
mvn clean install
```

2. **Run the application**:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Events

- **Create Event**: `POST /api/events`
  ```json
  {
    "name": "Tech Conference 2026",
    "location": "Convention Center",
    "eventDate": "2026-03-15T10:00:00",
    "capacity": 100
  }
  ```

- **Get Event by ID**: `GET /api/events/{id}`
- **Get All Events**: `GET /api/events`

### Registrations

- **Register for Event**: `POST /api/registrations`
  ```json
  {
    "eventId": 1,
    "attendeeName": "John Doe",
    "attendeeEmail": "john@example.com"
  }
  ```

- **Check-in with QR**: `POST /api/registrations/check-in`
  ```json
  {
    "qrToken": "550e8400-e29b-41d4-a716-446655440000"
  }
  ```

- **List Registrations by Event**: `GET /api/registrations/event/{eventId}`

## Key Features Implementation

### 1. QR Token Generation
Each registration receives a unique UUID-based QR token for check-in.

### 2. Capacity Management
The system validates available capacity before allowing new registrations.

### 3. Duplicate Prevention
- Unique constraint on `(event_id, attendee_email)` prevents duplicate registrations
- Unique QR tokens ensure one-time check-in

### 4. Race Condition Handling
Pessimistic locking (`@Lock(LockModeType.PESSIMISTIC_WRITE)`) prevents double check-ins when scanning the same QR code simultaneously.

### 5. Comprehensive Error Handling
- `ResourceNotFoundException` (404): Event/registration not found
- `BadRequestException` (400): Invalid QR token
- `ConflictException` (409): Capacity full, duplicate registration, already checked-in
- Validation errors return field-specific messages

## Database Schema

### Events Table
- `id` (PK, Auto-increment)
- `name` (VARCHAR 120)
- `location` (VARCHAR 120)
- `event_date` (DATETIME)
- `capacity` (INT)
- `created_at` (DATETIME)

### Registrations Table
- `id` (PK, Auto-increment)
- `event_id` (FK → events.id)
- `attendee_name` (VARCHAR 120)
- `attendee_email` (VARCHAR 160)
- `qr_token` (VARCHAR 80, UNIQUE)
- `checked_in` (BOOLEAN)
- `check_in_time` (DATETIME)
- `created_at` (DATETIME)

**Indexes**:
- `idx_reg_event` on `event_id`
- `idx_reg_qr` on `qr_token`

**Constraints**:
- Unique: `(event_id, attendee_email)`
- Unique: `qr_token`

## Configuration

The application uses `application.properties` for configuration:

- Server port: `8080`
- Database auto-update: `spring.jpa.hibernate.ddl-auto=update`
- SQL logging enabled for debugging
- Open-in-view disabled (recommended for Spring Boot 3.x)

## Testing

Use tools like **Postman**, **cURL**, or **Thunder Client** to test the API endpoints.

Example cURL for creating an event:
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot Workshop",
    "location": "Online",
    "eventDate": "2026-02-20T14:00:00",
    "capacity": 50
  }'
```

## License

This project is open-source and available for educational purposes.
