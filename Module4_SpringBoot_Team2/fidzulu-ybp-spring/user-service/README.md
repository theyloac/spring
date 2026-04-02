# user-service

User management and session microservice — port **8084**.

## Owned Models

- `User` — user accounts and profiles
- `Session` — login sessions and event tracking

## DTOs

- `UserDTO` — user response DTO (in `dto.response`)
- `SessionDTO` — session response DTO (in `dto.response`)
- `SessionWithToken` — session with auth token (in `dto.response`)

## Services

| Interface | Implementation |
|-----------|---------------|
| `UserService` | `UserServiceImpl` |
| `SessionService` | `SessionServiceImpl` |

## Dependencies

No inter-service dependencies — this is a foundational service.

## Common Imports

- `Role` enum from `fidzulu-common`
- `EventType` enum from `fidzulu-common`

## Run

```bash
./mvnw -pl user-service -am spring-boot:run
```

## Config

- Port: `8084`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
