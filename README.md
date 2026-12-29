# Employee Management API

REST API for managing employees built with Spring Boot, Spring Data JPA, and MySQL.

## Tech Stack
- Java 21
- Spring Boot 4.0.11
- Spring Data JPA / Hibernate
- MySQL 8
- Bean Validation
- SpringDoc OpenAPI (Swagger UI)
- JUnit 5 and Mockito

## Features
- Create, read, update, and delete employees
- Pagination and sorting
- Filter by department
- Search by name, email, or department
- Duplicate email validation with 409 Conflict
- Global exception handling with consistent error responses
- Request validation with field-level error messages
- Audit fields: createdAt and updatedAt
- Swagger UI API documentation
- Unit tests for service layer

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | /api/employees | Create a new employee |
| GET | /api/employees | Get all employees with pagination, sorting, filtering and search |
| GET | /api/employees/{id} | Get employee by ID |
| PUT | /api/employees/{id} | Update an existing employee |
| DELETE | /api/employees/{id} | Delete an employee by ID |

Example: `GET /api/employees?page=0&size=10&sortBy=salary&direction=desc&department=IT`

## Run Locally

1. Create MySQL database:
```sql
CREATE DATABASE employee_db;