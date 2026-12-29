# Week 3 - Spring Boot REST API with H2

BankPulse is now a Spring Boot REST API (Java 17, Spring Boot 3.3.5, Spring Data JPA, H2 in-memory database, Bean Validation).

## Run
`mvn spring-boot:run` then open http://localhost:8080/api/accounts (H2 console: http://localhost:8080/h2-console, JDBC URL jdbc:h2:mem:bankpulse, user sa).

## Endpoints
- GET /api/accounts - list all accounts
- GET /api/accounts/{id} - get one account (404 JSON error if missing)
- POST /api/accounts - create account (201 Created)
- PUT /api/accounts/{id} - update account
- DELETE /api/accounts/{id} - delete account (204 No Content)

Example body: {"ownerName":"Thurein Soe","accountType":"SAVINGS","balance":1500.00}
Validation: ownerName and accountType must not be blank; balance must be zero or positive.

## Demo
The GitHub Actions workflow `Week 3 Spring Boot Demo` (.github/workflows/week3-demo.yml) builds the app, starts it, and exercises every endpoint above including validation and 404 cases. See the Actions tab for the run log.

## What I learned
- Turning a console model into a JPA @Entity with a JpaRepository.
- Building a @RestController with DTO records so the API shape is separate from the entity.
- Bean Validation (@NotBlank, @PositiveOrZero) and a custom 404 exception handler.
- Configuring H2 in application.properties.
