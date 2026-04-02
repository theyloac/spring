# audit-service

Immutable audit logging microservice — port **8088**.

## Owned Models

- `AuditLog` — immutable record of system state changes

## Services

| Interface | Implementation |
|-----------|---------------|
| `AuditService` | `AuditServiceImpl` |

## Dependencies

No inter-service dependencies. Other services publish audit events to this service.

## Common Imports

- `AuditOperation` enum from `fidzulu-common`

## Run

```bash
./mvnw -pl audit-service -am spring-boot:run
```

## Config

- Port: `8088`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
