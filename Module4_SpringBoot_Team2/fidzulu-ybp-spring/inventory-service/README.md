# inventory-service

Inventory and stock management microservice — port **8082**.

## Owned Models

- `Inventory` — stock levels per product/location

## Services

| Interface | Implementation |
|-----------|---------------|
| `InventoryService` | `InventoryServiceImpl` |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| product-service | `productId` (Long) | Associates inventory with products |

## Run

```bash
./mvnw -pl inventory-service -am spring-boot:run
```

## Config

- Port: `8082`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
