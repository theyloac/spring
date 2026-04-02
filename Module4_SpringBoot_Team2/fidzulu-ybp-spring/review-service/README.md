# review-service

Product reviews microservice — port **8089**.

> **Stub service** — all methods currently throw `UnsupportedOperationException`. Implementation pending.

## Owned Models

- `Review` — product reviews with rating and text

## Services

| Interface | Implementation | Status |
|-----------|---------------|--------|
| `ReviewService` | `ReviewServiceImpl` | Stub (throws `UnsupportedOperationException`) |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| product-service | `productId` (Long) | Reviewed product |
| user-service | `userId` (Integer) | Review author |

## Run

```bash
./mvnw -pl review-service -am spring-boot:run
```

## Config

- Port: `8089`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
