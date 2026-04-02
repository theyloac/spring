# cart-service

Shopping cart microservice — port **8086**.

## Owned Models

- `Cart` — shopping cart per account
- `CartItem` — individual items in a cart

## Services

| Interface | Implementation |
|-----------|---------------|
| `CartService` | `CartServiceImpl` |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| product-service | `productId` (Long) | Product in cart items |
| pricing-service | via REST (future) | Price lookups |
| account-service | `accountId` (Integer) | Cart owner |

## Run

```bash
./mvnw -pl cart-service -am spring-boot:run
```

## Config

- Port: `8086`
- Profile: `dev` (default)
- Inter-service URLs: `services.product.url`, `services.pricing.url`, `services.account.url`
- Set Oracle credentials via `.env` or `application-dev.properties`
