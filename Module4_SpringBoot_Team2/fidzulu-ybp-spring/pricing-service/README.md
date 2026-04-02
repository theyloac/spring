# pricing-service

Pricing, currency, and tax microservice — port **8083**.

## Owned Models

- `Price` — product prices
- `Currency` — supported currencies
- `CurrencyRate` — exchange rates between currencies
- `Tax` — tax rates per category/region

## Services

| Interface | Implementation |
|-----------|---------------|
| `PriceService` | `PriceServiceImpl` |
| `CurrencyService` | `CurrencyServiceImpl` |
| `CurrencyRateService` | `CurrencyRateServiceImpl` |
| `TaxService` | `TaxServiceImpl` |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| product-service | `productId` (Long) | Associates prices with products |
| account-service | `regionId` (Integer) | Tax rates per region |

## Run

```bash
./mvnw -pl pricing-service -am spring-boot:run
```

## Config

- Port: `8083`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
