# product-service

Product catalog microservice — port **8081**.

## Owned Models

- `Product` — core product entity
- `ProductDetail` — extended product information
- `Brand` — product brands
- `Category` — product categories

## Services

| Interface | Implementation | Notes |
|-----------|---------------|-------|
| `ProductDetailService` | `ProductDetailServiceImpl` | Extends `AbstractProductDetailService` |
| `BrandService` | `BrandServiceImpl` | |
| `CategoryService` | `CategoryServiceImpl` | |

## Dependencies

No inter-service dependencies — this is a foundational service.

## Run

```bash
./mvnw -pl product-service -am spring-boot:run
```

## Config

- Port: `8081`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`
