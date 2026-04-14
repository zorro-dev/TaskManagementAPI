# Task Management API Documentation

**Base URL:** `http://localhost:8081`  
**Content-Type:** `application/json`

## Authentication

Protected endpoints require this header:

```text
Authorization: Bearer YOUR_TOKEN
```

## Register

**`POST /api/auth/register`**

```json
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "username": "john",
  "password": "password123"
}
```

Response: `201 Created`

```json
{
  "token": "jwt-token",
  "tokenType": "Bearer",
  "userId": "uuid",
  "username": "john",
  "role": "USER"
}
```

## Login

**`POST /api/auth/login`**

```json
{
  "username": "john",
  "password": "password123"
}
```

Response: `200 OK`

```json
{
  "token": "jwt-token",
  "tokenType": "Bearer",
  "userId": "uuid",
  "username": "john",
  "role": "USER"
}
```

## Get Current User

**`GET /api/users/me`**

Response: `200 OK`

```json
{
  "id": "uuid",
  "fullName": "John Doe",
  "email": "john@example.com",
  "username": "john",
  "role": "USER",
  "createdAt": "2026-04-14T10:30:00"
}
```

## Create Task

**`POST /api/tasks`**

```json
{
  "title": "Prepare client proposal",
  "description": "Create proposal for backend API project",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2026-04-20"
}
```

Response: `201 Created`

## Get My Tasks

**`GET /api/tasks`**

Response: `200 OK`

```json
[
  {
    "id": "uuid",
    "title": "Prepare client proposal",
    "description": "Create proposal for backend API project",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2026-04-20",
    "ownerId": "uuid",
    "ownerUsername": "john",
    "createdAt": "2026-04-14T10:30:00",
    "updatedAt": "2026-04-14T10:30:00"
  }
]
```

## Get One Task

**`GET /api/tasks/{id}`**

Returns only tasks owned by the logged-in user.

## Update Task

**`PUT /api/tasks/{id}`**

```json
{
  "title": "Prepare updated client proposal",
  "description": "Add pricing and timeline",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2026-04-22"
}
```

## Delete Task

**`DELETE /api/tasks/{id}`**

Response:

```text
Task deleted successfully
```

## Admin Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/users` | Get all users |
| `GET` | `/api/tasks/admin/all` | Get all tasks |

Admin endpoints require a user with role `ADMIN`.
