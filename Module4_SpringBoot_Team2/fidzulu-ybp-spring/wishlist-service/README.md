# wishlist-service

Wishlist microservice — port **8087**.

## Owned Models

- `Wishlist` — wishlist per account
- `WishlistItem` — individual products in a wishlist

## Services

| Interface | Implementation |
|-----------|---------------|
| `WishlistService` | `WishlistServiceImpl` |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| product-service | `productId` (Long) | Wishlisted products |
| account-service | `accountId` (Integer) | Wishlist owner |

## Run

```bash
./mvnw -pl wishlist-service -am spring-boot:run
```

## Config

- Port: `8087`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
