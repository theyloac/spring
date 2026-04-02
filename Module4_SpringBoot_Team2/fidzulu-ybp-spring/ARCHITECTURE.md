# FidZulu YBP — Architecture Overview

Multi-module Maven mono-repo implementing e-commerce microservices with Spring Boot 3.5.12 and Java 21.

---

## Module Layout

```
fidzulu-ybp-spring/
├── pom.xml                    ← Parent POM (packaging=pom)
├── fidzulu-common/            ← Shared JAR: enums, DTOs, exceptions, @Generated
├── product-service/           ← Product catalog (port 8081)
├── inventory-service/         ← Stock levels (port 8082)
├── pricing-service/           ← Prices, currencies, tax (port 8083)
├── user-service/              ← Users, sessions, auth (port 8084)
├── account-service/           ← Accounts, addresses, regions (port 8085)
├── cart-service/              ← Shopping carts (port 8086)
├── wishlist-service/          ← Wishlists (port 8087)
├── audit-service/             ← Audit logging (port 8088)
├── review-service/            ← Product reviews — stub (port 8089)
├── mvnw / mvnw.cmd           ← Maven Wrapper
├── .env.example               ← Environment variable template
└── db-connection-info.md      ← Oracle connection reference
```

---

## Port Assignments

| Service            | Port | Base Package             |
|--------------------|------|--------------------------|
| product-service    | 8081 | `com.fidzulu.product`    |
| inventory-service  | 8082 | `com.fidzulu.inventory`  |
| pricing-service    | 8083 | `com.fidzulu.pricing`    |
| user-service       | 8084 | `com.fidzulu.user`       |
| account-service    | 8085 | `com.fidzulu.account`    |
| cart-service       | 8086 | `com.fidzulu.cart`       |
| wishlist-service   | 8087 | `com.fidzulu.wishlist`   |
| audit-service      | 8088 | `com.fidzulu.audit`      |
| review-service     | 8089 | `com.fidzulu.review`     |

---

## Package Conventions

Each service module follows a consistent package structure aligned with the instructor-provided starter repo:

```
com.fidzulu.<domain>/
  <Domain>ServiceApplication.java     ← @SpringBootApplication + @Generated + Logger bean
  business/service/                   ← Service interfaces + implementations
  integration/mapper/                 ← MyBatis @Mapper interfaces
  restcontroller/                     ← REST controllers (future)
  model/                              ← Domain model POJOs
  dto/request/                        ← Inbound DTOs (future)
  dto/response/                       ← Outbound DTOs
  config/                             ← @Configuration classes (future)
  filter/                             ← HTTP servlet filters (future)
  exception/                          ← @RestControllerAdvice (future)
```

---

## Shared Library: `fidzulu-common`

A plain JAR (no Spring Boot plugin) providing cross-cutting types:

| Package                          | Contents                                                   |
|----------------------------------|------------------------------------------------------------|
| `com.fidzulu.common.enums`       | `Role`, `AccountType`, `EventType`, `AuditOperation`       |
| `com.fidzulu.common.exception`   | `EntityNotFoundException`, `DataIntegrityViolationException`, `ServiceUnavailableException` |
| `com.fidzulu.common.dto`         | `ProductSummaryDTO`, `AccountSummaryDTO`, `UserSummaryDTO`, `RegionDTO`, `CategoryDTO`, `BrandDTO` |
| `com.fidzulu.common.utils`       | `@Generated` annotation (JaCoCo exclusion marker)          |

**Rule:** Only enums, DTOs, exceptions, and annotations belong here. No Spring beans or model classes.

---

## Inter-Service Communication

Services communicate via **REST** using Spring's `RestClient` (to be implemented). Cross-service references use **IDs only** — no module imports another module's model classes.

### Example

```java
// cart-service does NOT import com.fidzulu.product.model.Product
// Instead, CartItem holds:
private Long productId;

// At runtime, cart-service calls product-service via REST to resolve product details
```

Inter-service URLs are configured as properties:

```properties
services.product.url=${PRODUCT_SERVICE_URL:http://localhost:8081}
services.pricing.url=${PRICING_SERVICE_URL:http://localhost:8083}
```

---

## Service Boundaries

| Service   | Owns                                          | Depends On (via REST)              |
|-----------|-----------------------------------------------|------------------------------------|
| product   | Product, ProductDetail, Brand, Category       | —                                  |
| inventory | Inventory                                     | product (productId)                |
| pricing   | Price, Currency, CurrencyRate, Tax            | product (productId), account (regionId) |
| user      | User, Session, UserDTO, SessionDTO            | —                                  |
| account   | Account, Address, AddressAudit, Region        | user (userId)                      |
| cart      | Cart, CartItem                                | product, pricing, account          |
| wishlist  | Wishlist, WishlistItem                        | product, account                   |
| audit     | AuditLog                                      | —                                  |
| review    | Review (stub)                                 | product, user                      |

---

## Configuration Profiles

| Profile  | Source File                  | Purpose                                   |
|----------|------------------------------|-------------------------------------------|
| `dev`    | `application-dev.properties` | Local Oracle credentials (git-ignored)     |
| `prod`   | `application-prod.properties`| Uses `${FIDZULU_DB_*}` environment vars    |
| `test`   | `application-test.properties`| HSQLDB in-memory for unit tests            |
| (none)   | `application.properties`     | Defaults: port, mybatis config, profile=dev|

`spring.profiles.default=dev` is set in each module's `application.properties`.

### Setting Up Local Dev

1. Copy `.env.example` → `.env` (for spring-dotenv) **OR**
2. Copy `application-dev.properties.example` → `application-dev.properties` in each module
3. Fill in your Oracle credentials

---

## Build Commands

```bash
# Build all modules
./mvnw compile

# Build a single module (and its dependencies)
./mvnw -pl product-service -am compile

# Run tests for all modules
./mvnw test

# Run a single service
./mvnw -pl product-service spring-boot:run

# Package all (produces JARs in each module's target/)
./mvnw package -DskipTests
```

---

## Docker

Each service has its own `Dockerfile` using a multi-stage build pattern:

```dockerfile
FROM eclipse-temurin:21-jre-alpine
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## Technology Stack

| Layer            | Choice                                    |
|------------------|-------------------------------------------|
| Framework        | Spring Boot 3.5.12                        |
| Java             | 21                                        |
| Build            | Maven (multi-module, parent POM)          |
| ORM              | MyBatis 3.0.5 (Spring Boot Starter)       |
| Database         | Oracle (ojdbc11 runtime)                  |
| Test DB          | HSQLDB (in-memory)                        |
| Env Config       | spring-dotenv 4.0.0                       |
| Code Gen         | Lombok                                    |

---

## Starter Repo Alignment

This project aligns with conventions from `Repo-Module4-FidZulu-SpringBoot-Starter`:

| Convention                         | Status      | Notes                                       |
|------------------------------------|-------------|---------------------------------------------|
| `business.service` package         | ✅ Adopted  | All services use `business.service`         |
| `integration.mapper` package       | ✅ Adopted  | Mapper interfaces ready for MyBatis XML     |
| `restcontroller` package           | ✅ Adopted  | Empty packages with `.gitkeep`              |
| `@Generated` annotation            | ✅ Adopted  | In `fidzulu-common`, applied to all `*Application.java` |
| Injectable `Logger` bean           | ✅ Adopted  | Prototype-scoped `@Bean` in every Application class |
| `FIDZULU_DB_*` env vars            | ✅ Adopted  | In all `application-prod.properties`        |
| `spring.profiles.default=dev`      | ✅ Adopted  | In all `application.properties`             |
| XML mapper resource path           | ✅ Adopted  | `classpath*:com/fidzulu/integration/mapper/*.xml` |
