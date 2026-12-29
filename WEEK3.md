# Week 3 - Spring Boot REST API with H2

BankPulse is now a Spring Boot REST API (Java 17, Spring Boot 3.3.5, Spring Data JPA, H2 in-memory database, Bean Validation). Account has a @OneToMany list of Transaction records; each Transaction is @ManyToOne to an Account.

## Run
`mvn spring-boot:run` then open http://localhost:8080/accounts (also mapped under /api/accounts). H2 console: http://localhost:8080/h2-console, JDBC URL jdbc:h2:mem:bankpulse, user sa.

## Endpoints
- POST /accounts - create account (201)
- GET /accounts - list all accounts
- GET /accounts/{id} - get one account (404 JSON error if missing)
- POST /accounts/{id}/deposit - body {"amount":250.00}
- POST /accounts/{id}/withdraw - body {"amount":100.00} (400 if insufficient funds)
- POST /accounts/{id}/transfer - body {"toAccountId":2,"amount":300.00}
- GET /accounts/{id}/transactions - transaction history for the account
- PUT /accounts/{id} - update account
- DELETE /accounts/{id} - delete account (204)

AccountService holds the deposit/withdraw/transfer logic with @Transactional; every operation saves a Transaction row. DTO records with @NotBlank/@PositiveOrZero/@Positive validation.

## Demo
The GitHub Actions workflow `Week 3 Spring Boot Demo` builds the app, starts it, and exercises every endpoint above including validation and 404 cases. See the Actions tab for the run log.

## What I learned
- Turning a console model into JPA entities with a @OneToMany/@ManyToOne relationship.
- Putting business logic in a @Service with @Transactional so transfers are atomic.
- Building a @RestController with DTO records, Bean Validation and a custom 404 handler.
- Configuring H2 in application.properties.
