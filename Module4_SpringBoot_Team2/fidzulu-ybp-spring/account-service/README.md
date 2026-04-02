
# account-service

## Service Responsibility

The Account microservice defines and manages the types of user identities within the e-commerce platform. An Account represents a user's role and access context—either as a Personal or Business entity. This service is responsible for:

- Defining what type of account a user has (Personal or Business), which determines their experience and visibility within the platform.
- Enforcing that each user can have at most one Personal and one Business account.
- Providing the foundation for access control, feature visibility, and tailored user experiences based on account type.
- Serving as the authoritative source for account-related data, which other services (such as order, catalog, or analytics) may reference to determine user context.
- (Currently) Managing associated address and region data, with plans to migrate these to dedicated services as the platform evolves.

**In summary:**
The Account service is the gateway for understanding and managing user roles and access within the e-commerce ecosystem, enabling differentiated experiences and permissions for Personal and Business users.

---

Account, address, and region management microservice — port **8085**.

This service follows a clean separation of concerns:
- **Controllers** are responsible only for mapping HTTP requests to service calls and returning responses. All business logic, validation, and error handling are delegated to the service layer.
- **Service layer** implements all business rules, validation, and exception throwing. Controllers only handle the happy path and delegate all logic to the service.
- **DTOs** are used for all input and output: endpoints accept `AccountRequestDTO` and return `AccountResponseDTO`, never exposing the entity directly.
- The `Account` model uses the field `active` (not `isActive`) for boolean status, ensuring consistent Lombok getter/setter generation and JSON serialization.
- **Global exception handling** is provided by `GlobalExceptionHandler`, which returns appropriate HTTP status codes for validation errors, data integrity violations, unique constraint conflicts, and missing resources (404 for `EntityNotFoundException`).

## Owned Models

- `Account` — customer accounts
- `Address` — mailing/billing addresses
- `AddressAudit` — address change audit trail
- `Region` — geographic regions

## Services

| Interface | Implementation |
|-----------|---------------|
| `AccountService` | `AccountServiceImpl` |
| `AddressService` | `AddressServiceImpl` |
| `RegionService` | `RegionServiceImpl` |

## Dependencies

| Service | Reference | Purpose |
|---------|-----------|---------|
| user-service | `userId` (Integer) | Account owner / audit change tracking |

## Common Imports

- `AccountType` enum from `fidzulu-common`

## Run

```bash
./mvnw -pl account-service -am spring-boot:run
```

## Config

- Port: `8085`
- Profile: `dev` (default)
- Set Oracle credentials via `.env` or `application-dev.properties`

## API Endpoints


### Create Account
- **POST** `/api/accounts`
- **Request Body:** (AccountRequestDTO)
  - `accId` (Integer, required): Account ID (must be provided by client; see below)
  - `userId` (Integer, required): User ID
  - `type` (AccountType, required): Account type (`PERSONAL`, `BUSINESS`, etc.)
  - `regId` (Integer, required): Region ID
  - `active` (Boolean, optional): Active status (defaults to true if null)
- **Responses:**
  - `201 Created`: Account created (returns AccountResponseDTO)
  - `400 Bad Request`: Validation or data integrity error
  - `409 Conflict`: Account with same userId and type exists, or unique constraint violated



### Get All Accounts
- **GET** `/api/accounts`
- **Response:**
  - `200 OK`: List of all accounts as AccountResponseDTOs (empty array if none)



### Get Account by ID
- **GET** `/api/accounts/{id}`
- **Response:**
  - `200 OK`: Account found (AccountResponseDTO)
  - `404 Not Found`: No account with given ID (handled by EntityNotFoundException)



### Get Accounts by User ID
- **GET** `/api/accounts/user/{userId}`
- **Response:**
  - `200 OK`: List of accounts for user as AccountResponseDTOs (empty array if none)



### Update Account Active Status
- **PATCH** `/api/accounts/{id}/active`
- **Request Body:** (UpdateAccountActiveStatusRequestDTO)
  - `active` (Boolean, required): New active status for the account
- **Responses:**
  - `204 No Content`: Account active status updated successfully
  - `400 Bad Request`: Validation error (e.g., missing or invalid `active` field, malformed JSON, or non-integer `id`)
  - `404 Not Found`: No account with given ID (handled by EntityNotFoundException)

## Design Choices & Type Handlers

### AccountTypeHandler
- **Purpose:** Maps the `AccountType` Java enum to its database representation and back.
- **Reasoning:** Ensures type safety and clear mapping between Java and DB values, supporting extensibility for new account types.

### BooleanToYNTypeHandler
- **Purpose:** Converts Java `Boolean` values to `'Y'`/`'N'` strings for the database, and vice versa.
- **Reasoning:** The database stores booleans as `'Y'`/`'N'` (not native boolean). This handler provides seamless conversion, keeping Java code idiomatic.

## accId Field (Manual Input)
- **Current Behavior:** `accId` must be provided by the client when creating an account.
- **Reasoning:** The database does not currently auto-increment this field.
- **TODO:** Update schema and code to support auto-increment/sequence for `accId` in the future, so clients do not need to provide it.



## Validation & Error Handling
- All required fields are validated using `@NotNull`.
- Global exception handling ensures:
  - 400 for validation/data errors
  - 409 for unique constraint violations
  - 404 for missing resources (EntityNotFoundException)
  - Generic, non-leaky error messages

## Testing
- Comprehensive MockMvc tests cover all endpoints, including success, validation, and error scenarios.

## OpenAPI/Swagger
- API documentation is available via Swagger UI (springdoc-openapi).

## Domain Notes & Future Plans

### AccountType Enum Location
- The `AccountType` enum is currently located in the shared `fidzulu-common` module. This is intentional, as it may be used for validation or business logic across multiple services in the future (e.g., user-service, validation gateways, or reporting).


### Platform Context
- This service is part of a broader e-commerce platform, providing foundational account management for users and businesses.

