# Task Management API (Mini Project 1)

A Spring Boot REST API to manage **users** and their **tasks**. Data is kept **in memory** (it resets when the app restarts).

- Java 21, Spring Boot 4.2 (Spring Web + Validation)
- Run `TaskmanagerApplication`, then call the API on `http://localhost:8080`
- Postman collection: `Task-Management-API.postman_collection.json` (import it into Postman)

## Data model

```
User (id, name, email)  1 ─────< *  Task (id, title, description, status, user)
```
Many tasks belong to one user (many-to-one). `status` is one of `TODO`, `IN_PROGRESS`, `DONE`. New tasks start as `TODO`.

## Project structure

```
com.example.taskmanager
├─ user/        User, UserDtos, UserRepository, UserService, UserController
├─ task/        Task, TaskStatus, TaskDtos, TaskRepository, TaskService, TaskController
└─ exception/   ResourceNotFoundException, ConflictException, GlobalExceptionHandler
```
Request flow: **Controller** (HTTP) → **Service** (business rules) → **Repository** (in-memory storage). Every class gets its dependencies through **constructor injection**.

## Endpoints

### Users
| Method | URL | What it does | Success |
|---|---|---|---|
| POST | `/api/users` | Create a user | 201 |
| GET | `/api/users` | List all users | 200 |
| GET | `/api/users/{id}` | Get one user | 200 |
| GET | `/api/users/{id}/tasks` | All tasks of one user | 200 |
| PUT | `/api/users/{id}` | Update a user | 200 |
| DELETE | `/api/users/{id}` | Delete a user (only if they have no tasks) | 204 |

### Tasks
| Method | URL | What it does | Success |
|---|---|---|---|
| POST | `/api/tasks` | Create a task for a user | 201 |
| GET | `/api/tasks` | List all tasks | 200 |
| GET | `/api/tasks?status=TODO&userId=1` | Search by status and/or user (both optional) | 200 |
| GET | `/api/tasks/{id}` | Get one task | 200 |
| PUT | `/api/tasks/{id}` | Replace a task (all fields) | 200 |
| PATCH | `/api/tasks/{id}` | Change only some fields, e.g. `{"status":"DONE"}` | 200 |
| DELETE | `/api/tasks/{id}` | Delete a task | 204 |

## Validation rules
- User: `name` required, `email` required and must be a valid email, email must be unique
- Task: `title` required (max 100 characters), `userId` required and must exist; PUT also needs `status`

## Error responses
Every error has the same JSON shape, built in `GlobalExceptionHandler`:
```json
{ "timestamp": "...", "status": 400, "error": "Bad Request", "message": "Validation failed",
  "fields": { "title": "Title is required" } }
```
| Status | When |
|---|---|
| 400 Bad Request | Validation failed, broken JSON, wrong type (`/api/tasks/abc`, `?status=FINISHED`) |
| 404 Not Found | User or task id does not exist |
| 409 Conflict | Email already used, or deleting a user who still has tasks |
