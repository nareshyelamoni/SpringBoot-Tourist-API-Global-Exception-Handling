
# Tourist Management REST API with Global Exception Handling

A Spring Boot REST API designed to manage tourist information with complete CRUD operations, centralized exception handling, and structured JSON error responses.

This project demonstrates RESTful API development, Spring Data JPA, layered architecture, custom exceptions, and global exception handling using Spring Boot.

## Features

- Register new tourists
- Retrieve tourist information by ID
- Retrieve all tourist records
- Update complete tourist information using PUT
- Partially update tourist budget using PATCH
- Delete tourist records by ID
- Custom exception handling
- Centralized global exception handling
- Structured JSON error responses with timestamps
- HTTP status management using ResponseEntity
- API testing using Postman

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object Relational Mapping |
| Jakarta Persistence | Entity mapping |
| Jackson | JSON processing |
| Maven | Dependency management |
| Postman | API testing |
| Git and GitHub | Version control |

## Project Architecture

The application follows a layered architecture to ensure separation of concerns and maintainability.

```text
Client / Postman
       |
       v
REST Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
Database

Exceptions propagated to Spring MVC
       |
       v
Global Exception Handler
       |
       v
Structured JSON Error Response
```

## Project Structure

```text
TouristManagementAPIGlobalException/
├── src/main/java/com/naresh/
│   └── TouristManagementAPIGlobalException/
│       ├── advice/
│       │   ├── ErrorDetails.java
│       │   └── TouristControllerAdvice.java
│       ├── dao/
│       │   └── ITouristRepo.java
│       ├── exception/
│       │   └── TouristNotFoundException.java
│       ├── model/
│       │   └── Tourist.java
│       ├── service/
│       │   ├── ITouristService.java
│       │   └── TouristService.java
│       └── web/
│           └── TouristRestApi.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
├── .gitignore
└── README.md
```

## Tourist Entity

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Unique tourist identifier |
| name | String | Tourist name |
| city | String | Tourist city |
| packageType | String | Selected travel package |
| budget | Double | Tourist travel budget |

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/regTourist` | Register a new tourist |
| GET | `/getTourist/{id}` | Retrieve tourist by ID |
| GET | `/getAllTourist` | Retrieve all tourists |
| PUT | `/updateTourist` | Update complete tourist information |
| PATCH | `/updateTourists/{id}/{budget}` | Update tourist budget |
| DELETE | `/deleteTourists/{id}` | Delete tourist by ID |

## API Request and Response Examples

### 1. Register Tourist

**POST** `/regTourist`

Request Body:

```json
{
    "name": "Naresh",
    "city": "Hyderabad",
    "packageType": "Premium",
    "budget": 25000
}
```

Example Response:

```text
Tourist info register with id 1
```

HTTP Status: `201 Created`

### 2. Retrieve Tourist by ID

**GET** `/getTourist/1`

Example Response:

```json
{
    "id": 1,
    "name": "Naresh",
    "city": "Hyderabad",
    "packageType": "Premium",
    "budget": 25000
}
```

HTTP Status: `200 OK`

### 3. Retrieve All Tourists

**GET** `/getAllTourist`

Returns a JSON array containing all registered tourist records.

HTTP Status: `200 OK`

### 4. Update Complete Tourist Information

**PUT** `/updateTourist`

Request Body:

```json
{
    "id": 1,
    "name": "Naresh",
    "city": "Bangalore",
    "packageType": "Luxury",
    "budget": 35000
}
```

Updates the complete information of an existing tourist.

HTTP Status: `200 OK`

### 5. Update Tourist Budget

**PATCH** `/updateTourists/1/45000`

Updates only the tourist budget without modifying other fields.

HTTP Status: `200 OK`

### 6. Delete Tourist

**DELETE** `/deleteTourists/1`

Deletes the tourist record associated with the specified ID.

HTTP Status: `200 OK`

## Global Exception Handling

The application implements centralized exception handling using:

- `@RestControllerAdvice`
- `@ExceptionHandler`
- Custom exception classes
- Structured error response objects
- ResponseEntity
- LocalDateTime

Instead of writing repeated try-catch blocks inside every controller method, exceptions are propagated to a centralized exception handler.

### Custom Exception

`TouristNotFoundException` is thrown when a tourist record does not exist in the database.

### Error Response Structure

The `ErrorDetails` class contains the following fields:

| Field | Description |
|---|---|
| statusCode | HTTP error status description |
| msg | Error message |
| localDateTime | Timestamp of the error |

### Tourist Not Found Exception

Example Request:

```http
GET /getTourist/999
```

Expected Response:

```json
{
    "statusCode": "404 Not Found",
    "msg": "Tourist with given id not found",
    "localDateTime": "2026-12-18T15:51:00"
}
```

Expected HTTP Status: `404 Not Found`

### General Exception Handling

Unexpected exceptions are handled centrally without exposing sensitive internal error details to the client.

Example Response:

```json
{
    "statusCode": "500 Internal Server Error",
    "msg": "An unexpected error occurred",
    "localDateTime": "2026-12-18T15:51:00"
}
```

HTTP Status: `500 Internal Server Error`

## Exception Handling Workflow

```text
Client Request
      |
      v
REST Controller
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
Tourist Record Not Found
      |
      v
TouristNotFoundException
      |
      v
@RestControllerAdvice
      |
      v
@ExceptionHandler
      |
      v
Structured JSON Error Response
```

## Benefits of Global Exception Handling

- Reduces duplicate exception handling code
- Improves controller readability
- Centralizes error management
- Provides consistent API error responses
- Improves application maintainability
- Prevents unnecessary exposure of internal error details

## HTTP Status Codes

| Status Code | Description |
|---|---|
| 200 OK | Successful retrieval, update or deletion |
| 201 Created | Tourist registered successfully |
| 404 Not Found | Requested tourist does not exist |
| 500 Internal Server Error | Unexpected application error |

## Installation and Setup

### Prerequisites

- Java JDK compatible with the project
- Maven
- Configured relational database
- Eclipse or IntelliJ IDEA
- Postman
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/nareshyelamoni/SpringBoot-Tourist-API-Global-Exception-Handling.git
```

### Step 2: Navigate to the Project

```bash
cd SpringBoot-Tourist-API-Global-Exception-Handling
```

### Step 3: Configure the Database

Update the database configuration in:

```text
src/main/resources/application.properties
```

Configure the required database URL, username, password, and JPA properties.

Avoid committing sensitive database credentials to GitHub.

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Default application URL:

```text
http://localhost:8080
```

### Step 5: Test the REST APIs

Open Postman and test the available endpoints using their respective HTTP methods.

For POST and PUT requests, select Body, raw, and JSON.

## API Testing

API testing was performed using Postman.

Operations covered by the project:

- POST - Tourist registration
- GET - Retrieve tourist by ID
- GET - Retrieve all tourists
- PUT - Complete tourist update
- PATCH - Partial budget update
- DELETE - Tourist deletion
- Custom exception handling
- Global exception handling

## Key Learning Outcomes

Through this project, I gained practical experience in:

- Developing RESTful APIs using Spring Boot
- Implementing complete CRUD operations
- Working with Spring Data JPA and Hibernate
- Understanding PUT and PATCH operations
- Creating custom exception classes
- Implementing centralized global exception handling
- Using @RestControllerAdvice and @ExceptionHandler
- Creating structured JSON error responses
- Managing HTTP status codes
- Removing repetitive try-catch blocks from controllers
- Following layered application architecture
- Testing REST APIs using Postman

## Future Enhancements

- Jakarta Bean Validation
- Request and Response DTOs
- Dedicated handlers for invalid client requests
- Swagger and OpenAPI documentation
- Pagination and sorting
- Constructor-based dependency injection
- Spring Security integration
- JWT authentication and authorization
- Microsoft SQL Server integration
- ReactJS frontend integration
- JUnit and Mockito testing
- Docker containerization
- CI/CD pipeline integration

## Author

**Yelamoni Naresh**

Aspiring Java Backend and Full Stack Developer

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)

---

Developed as part of my hands-on Java Backend Development learning journey.
