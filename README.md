# Task Management API

A Spring Boot REST API for managing personal tasks with JWT authentication. This project is designed as a freelancing portfolio backend with authentication, protected routes, DTOs, validation, exception handling, and MySQL persistence.

## Features

- User registration and login
- JWT-based authentication
- Password hashing with BCrypt
- Create, read, update, and delete personal tasks
- Task status: `TODO`, `IN_PROGRESS`, `DONE`
- Task priority: `LOW`, `MEDIUM`, `HIGH`
- Users can only manage their own tasks
- Admin-only endpoints for viewing all users and tasks
- Request validation with field-level error messages
- Environment-variable based configuration
- Test profile using an in-memory H2 database
- Swagger/OpenAPI documentation

## Tech Stack

- Java 17
- Spring Boot 4
- Spring Web
- Spring Security
- Spring Data JPA
- Spring Validation
- JWT
- MySQL
- H2 for tests
- Lombok
- Maven

## Requirements

- Java 17 or newer
- MySQL
- Maven, or the included Maven wrapper

## Database Setup

```sql
CREATE DATABASE task_management;
```

## Environment Variables

| Variable | Example |
| --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/task_management` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `password` |
| `JWT_SECRET` | Long Base64 secret |
| `JWT_EXPIRATION_MS` | `86400000` |
| `SERVER_PORT` | `8081` |
| `ADMIN_ENABLED` | `true` |
| `ADMIN_USERNAME` | `admin` |
| `ADMIN_PASSWORD` | `admin123` |

## Run The App

```bash
export DB_URL=jdbc:mysql://localhost:3306/task_management
export DB_USERNAME=root
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

Base URL:

```text
http://localhost:8081
```

Swagger UI:

```text
http://localhost:8081/swagger-ui.html
```

## Run Tests

```bash
./mvnw test
```

Tests use H2, so they do not need your local MySQL credentials.

## Main Endpoints

| Method | Endpoint | Access | Description |
| --- | --- | --- | --- |
| `POST` | `/api/auth/register` | Public | Register a user |
| `POST` | `/api/auth/login` | Public | Login and receive JWT |
| `GET` | `/api/users/me` | User | Get current profile |
| `GET` | `/api/users` | Admin | Get all users |
| `POST` | `/api/tasks` | User | Create task |
| `GET` | `/api/tasks` | User | Get current user's tasks |
| `GET` | `/api/tasks/{id}` | User | Get one owned task |
| `PUT` | `/api/tasks/{id}` | User | Update owned task |
| `DELETE` | `/api/tasks/{id}` | User | Delete owned task |
| `GET` | `/api/tasks/admin/all` | Admin | Get all tasks |

## Register

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Doe",
    "email": "john@example.com",
    "username": "john",
    "password": "password123"
  }'
```

## Login

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john",
    "password": "password123"
  }'
```

Copy the `token` from the response and use it as:

```text
Authorization: Bearer YOUR_TOKEN
```

## Create Task

```bash
curl -X POST http://localhost:8081/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "title": "Prepare client proposal",
    "description": "Create proposal for backend API project",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2026-04-20"
  }'
```

## Validation Error Example

```json
{
  "timestamp": "2026-04-14T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "fieldErrors": {
    "title": "Title is required"
  }
}
```

## Portfolio Description

Spring Boot Task Management REST API with JWT authentication, CRUD tasks, user-specific authorization, admin endpoints, validation, exception handling, MySQL, and API documentation.
