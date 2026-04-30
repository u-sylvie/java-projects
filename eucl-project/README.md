# EUCL Prepaid Tokens Backend

Spring Boot backend for user registration, JWT authentication, meter registration, token purchase/validation/search, and token expiry notifications.

## Tech stack
- Java 17
- Spring Boot 3
- Spring Security + JWT
- PostgreSQL + Flyway migrations
- Swagger/OpenAPI

## Run
1. Create PostgreSQL database and update credentials in `src/main/resources/application.properties`.
2. Start app:
   - If Maven installed: `mvn spring-boot:run`
   - Or use your IDE run configuration on `PrepaidTokensBackendApplication`.
3. Open Swagger: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Implemented requirements
- User signup/login with roles `ROLE_ADMIN` and `ROLE_CUSTOMER`
- Admin-only meter registration (6-digit unique meter numbers)
- Customer/Admin token purchase:
  - Meter number format: 6 alphanumeric characters
  - Amount must be >= 100 and a multiple of 100
  - 100 RWF = 1 day
  - Maximum 5 years (1825 days)
  - Generated token is unique 16-digit
- Purchased token table includes required columns and constraints
- Token validation returns token days and status
- Meter-based token history lookup
- Human-readable token format `4321-8765-9865-5468`
- Stored DB routine `sp_generate_expiring_token_notifications`
- Notification records + email dispatch API for customers

## Main APIs
- `POST /api/auth/signup`
- `POST /api/auth/login`
- `POST /api/meters` (ADMIN)
- `POST /api/tokens/purchase` (ADMIN/CUSTOMER)
- `GET /api/tokens/validate/{token}` (ADMIN/CUSTOMER)
- `GET /api/tokens?meterNumber=XXXXXX` (ADMIN/CUSTOMER)
- `POST /api/notifications/dispatch` (ADMIN)

## Notes
- JWT is required for all endpoints except `/api/auth/**` and Swagger docs.
- Configure SMTP settings in `application.properties` to send real emails.
