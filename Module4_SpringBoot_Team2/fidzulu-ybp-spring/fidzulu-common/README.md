# fidzulu-common

Shared library JAR for the FidZulu YBP microservices.

## Purpose

Provides cross-cutting types used by multiple services: enums, inter-service DTOs, common exceptions, and utility annotations. This module has **no Spring Boot plugin** — it produces a plain JAR.

## Contents

| Package | Types |
|---------|-------|
| `com.fidzulu.common.enums` | `Role`, `AccountType`, `EventType`, `AuditOperation` |
| `com.fidzulu.common.dto` | `ProductSummaryDTO`, `AccountSummaryDTO`, `UserSummaryDTO`, `RegionDTO`, `CategoryDTO`, `BrandDTO` |
| `com.fidzulu.common.exception` | `EntityNotFoundException`, `DataIntegrityViolationException`, `ServiceUnavailableException` |
| `com.fidzulu.common.utils` | `@Generated` (JaCoCo exclusion annotation) |

## Rules

- Only enums, DTOs, exceptions, and annotations belong here
- No Spring beans, no model classes, no service logic
- All service modules depend on this module

## Build

```bash
./mvnw -pl fidzulu-common compile
```
