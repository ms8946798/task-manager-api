# Task Manager REST API

Spring Boot REST API with JWT login, per-user protected tasks, JPA, Swagger docs, unit tests and Docker.

## Run
With Docker:
```
docker compose up --build
```
Or with JDK 17+ and Maven:
```
mvn spring-boot:run
```
Uses in-memory H2 by default, so data resets on restart.

## Try it
1. Open http://localhost:8080/swagger-ui.html
2. Call `POST /api/auth/register` with `{"username":"mohan","password":"secret123"}`
3. Copy the `token`, click **Authorize**, paste it
4. Use the `/api/tasks` endpoints

## Endpoints
| Method | Endpoint | Auth | Action |
|---|---|---|---|
| POST | /api/auth/register | No | Create account, returns JWT |
| POST | /api/auth/login | No | Log in, returns JWT |
| GET | /api/tasks | Yes | List your tasks |
| GET | /api/tasks/{id} | Yes | Get one task |
| POST | /api/tasks | Yes | Create task |
| PUT | /api/tasks/{id} | Yes | Update task |
| DELETE | /api/tasks/{id} | Yes | Delete task |

Task status is `TODO`, `IN_PROGRESS` or `DONE`. Users only see their own tasks.

## Tests
`mvn test`

## Configuration
Set `JWT_SECRET` (32+ characters) before deploying anywhere public.
