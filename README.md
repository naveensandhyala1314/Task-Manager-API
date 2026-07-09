# Task Manager API

A small backend REST API for managing personal tasks, built with **Java 17** and **Spring Boot 3**. Built to practice and demonstrate core backend patterns: secure REST APIs, JWT authentication, layered architecture, and JPA-based persistence.

## Tech Stack

- **Java 17**, **Spring Boot 3**
- **Spring Web** – REST controllers
- **Spring Data JPA** – persistence layer, repository pattern
- **Spring Security + JWT (jjwt)** – stateless authentication and authorization
- **H2 (in-memory database)** – zero-config local database for easy setup; swappable for MySQL/PostgreSQL
- **Maven** – build and dependency management
- **JUnit 5** – testing

## Features

- User registration and login with hashed passwords (BCrypt)
- Stateless JWT-based authentication — no server-side sessions
- Full CRUD on tasks (create, read, update, delete), scoped per authenticated user
- Layered architecture: Controller → Service → Repository → Entity
- Request validation on incoming payloads

## Running Locally

```bash
git clone https://github.com/<your-username>/task-manager-api.git
cd task-manager-api
mvn spring-boot:run
```

The API starts on `http://localhost:8080`. No external database setup is needed — it runs on an in-memory H2 database.

## API Endpoints

| Method | Endpoint            | Description                        | Auth required |
|--------|---------------------|-------------------------------------|----------------|
| POST   | `/api/auth/register`| Register a new user                | No             |
| POST   | `/api/auth/login`   | Log in, returns a JWT              | No             |
| GET    | `/api/tasks`        | List the current user's tasks      | Yes (Bearer)   |
| POST   | `/api/tasks`        | Create a new task                  | Yes (Bearer)   |
| PUT    | `/api/tasks/{id}`   | Update a task                      | Yes (Bearer)   |
| DELETE | `/api/tasks/{id}`   | Delete a task                      | Yes (Bearer)   |

### Example: Register

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"naveen","password":"password123"}'
```

### Example: Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"naveen","password":"password123"}'
```

Returns a JSON body with a `token`. Use it as a Bearer token for the `/api/tasks` endpoints:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{"title":"Finish JWT demo","description":"Wrap up the auth flow","completed":false}'
```

## Notes

This project was scaffolded with AI-assisted development (Claude) for boilerplate and structure, then reviewed and adjusted by hand — the same workflow described in my resume: using AI tools to speed up repetitive setup and CRUD code while still owning the design and reviewing everything that gets committed.

## Possible Next Steps

- Swap H2 for PostgreSQL/MySQL with Docker Compose
- Add pagination and filtering on `/api/tasks`
- Add refresh tokens
- Deploy to a free-tier cloud host (Render/Railway) for a live demo link
