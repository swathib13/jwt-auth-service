# JWT Auth Service

A production-ready JWT authentication and authorization microservice built with Spring Boot 3 and Spring Security.

## Features

- **JWT Token Authentication** — stateless auth with access + refresh tokens
- **Role-Based Access Control** — `ROLE_USER`, `ROLE_ADMIN` with endpoint-level security
- **BCrypt Password Hashing** — secure credential storage
- **Token Refresh Flow** — silent token renewal without re-authentication
- **Request Validation** — input validation with Jakarta Bean Validation
- **H2 In-Memory DB** — zero-config development database (swap for PostgreSQL in prod)

## API Endpoints

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/auth/register` | Register a new user | Public |
| POST | `/api/auth/login` | Login and get tokens | Public |
| POST | `/api/auth/refresh` | Refresh access token | Bearer token |
| GET | `/api/users/me` | Get current user profile | Authenticated |

## Quick Start

```bash
./mvnw spring-boot:run
```

Register:
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"swathi","password":"secret123","email":"swathi@example.com"}'
```

Login:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"swathi","password":"secret123"}'
```

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Security
- JJWT 0.12
- H2 / PostgreSQL
- Maven
