# Money Transfer Service

Spring Boot backend for a small money transfer application: users, accounts in
different currencies, transfers with currency conversion, transfer rules and history.

## Requirements
- Java 17 or newer (check with `java -version`)
- Internet access (used for exchange rates and to download dependencies)
- Maven is not needed, the project includes the Maven wrapper

## Run the application

Windows:
```
mvnw.cmd spring-boot:run
```

macOS / Linux:
```
chmod +x mvnw
./mvnw spring-boot:run
```

The app starts on **http://localhost:8082**. It uses an in-memory H2 database,
so no database setup is needed and data resets on every restart.

Interactive API docs (Swagger UI): http://localhost:8082/swagger-ui.html

## Run the tests

Windows: `mvnw.cmd clean test`   macOS / Linux: `./mvnw clean test`

Tests do not call the internet. The exchange rate service is mocked.

## API

| Method | Path | Purpose |
|---|---|---|
| POST | /api/users | create a user |
| POST | /api/users/{userId}/accounts | open an account (currency, optional openingBalance) |
| GET | /api/accounts/{id} | view an account and its balance |
| POST | /api/transfers | transfer money between two accounts |
| GET | /api/accounts/{id}/transfers | transfer history of an account |

Quick try (use Swagger UI or Postman; sample bodies):

Create user: `{"name":"Anna","email":"anna@mail.com"}`
Open account: `{"currency":"EUR","openingBalance":1000}`
Transfer: `{"sourceAccountId":"<id>","targetAccountId":"<id>","amount":100}`

## Transfer rules

A transfer is rejected (HTTP 422) when it breaks any rule, and the response lists all of them:
- Single transfer limit: amount more than 1,000
- Daily limit: successful transfers today plus this one more than 2,500
- Cross-currency limit: different currencies and amount more than 500

Limits are configurable in `src/main/resources/application.yaml`.

Errors use this format:
```
{ "trace-id": "...", "status": 422, "message": "Rules violated: Single transfer limit, Cross-currency limit" }
```

## Design notes
- Money uses `BigDecimal`, rounded HALF_UP to 2 decimals.
- Rules are separate classes, so adding a rule means adding one class.
- Failed transfers are saved in the history with a reason.
- Accounts are locked during a transfer to prevent double spending.
- The exchange rate is fetched outside the database transaction and stored with each transfer.
- Authentication is out of scope.
