# Spring Boot Employee REST API with Validation

A small Spring Boot REST API demonstrating:

- `POST /api/employees`
- Bean Validation on request DTO fields
- `201 Created` with a `Location` response header for successful creation
- `400 Bad Request` with field-level validation messages
- `409 Conflict` when an email address already exists
- Global exception handling with `@RestControllerAdvice`

## Requirements

- Java 17 or later
- Maven 3.6+ (or use an IDE with Maven support)

## Project structure

```text
spring-boot-employee-validation/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/example/employeevalidation/
        │       ├── EmployeeValidationApplication.java
        │       ├── employee/
        │       │   ├── Employee.java
        │       │   ├── EmployeeDto.java
        │       │   ├── EmployeeRepository.java
        │       │   ├── EmployeeService.java
        │       │   ├── EmployeeController.java
        │       │   └── DuplicateEmailException.java
        │       └── exception/
        │           └── GlobalExceptionHandler.java
        └── resources/
            └── application.properties
```

## Run the application

From the project root:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

This sample uses an H2 in-memory database. Data is cleared when the application stops.

## API endpoint

**Method:** `POST`

**URL:** `http://localhost:8080/api/employees`

**Header:** `Content-Type: application/json`

### 1. Successful request

```json
{
  "name": "Srinidhi",
  "email": "srinidhi@example.com",
  "salary": 30000
}
```

Expected status: **201 Created**

Example response body:

```json
{
  "id": 1,
  "name": "Srinidhi",
  "email": "srinidhi@example.com",
  "salary": 30000.0
}
```

The response also includes a `Location` header such as:

```text
/api/employees/1
```

### 2. Invalid request

```json
{
  "name": " ",
  "email": "wrong-email",
  "salary": -100
}
```

Expected status: **400 Bad Request**

Example response:

```json
{
  "name": "Name is required",
  "email": "Enter a valid email",
  "salary": "Salary must be greater than zero"
}
```

### 3. Duplicate email

First create an employee, then send another valid request with the same email.

Expected status: **409 Conflict**

Example response:

```json
{
  "email": "Email already exists"
}
```

## Validation rules

| Field | Rules |
|---|---|
| name | `@NotBlank` |
| email | `@NotBlank`, `@Email` |
| salary | `@NotNull`, `@Positive` |

## Main request flow

```text
Client / Postman
      |
      v
EmployeeController
      |
      | @Valid checks EmployeeDto
      |
      v
EmployeeService
      |
      | Checks whether email already exists
      |
      v
EmployeeRepository
      |
      | Saves employee
      |
      v
201 Created + Location header
```

If validation fails, `GlobalExceptionHandler` returns 400. If the service detects a duplicate email, it returns 409.

## Notes

- The DTO is a Java record, so accessors are called as `dto.name()`, `dto.email()`, and `dto.salary()`.
- `spring-boot-starter-validation` supplies Bean Validation support.
- The database unique constraint provides an additional safeguard against duplicate email values. The service-level existence check provides the requested 409 response for ordinary duplicate submissions.
- For production use, consider handling database uniqueness races explicitly and avoid exposing internal exception details.
