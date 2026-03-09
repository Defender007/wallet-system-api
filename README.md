# Wallet System API

## Project Overview

This project implements a RESTful Wallet Management API built with Spring Boot.
It allows users to create wallets, fund them, debit them, and retrieve wallet details.

The application uses an H2 in-memory database and provides interactive API documentation using Swagger UI.

---

## Technology Stack

* Java 17
* Spring Boot 3
* Maven
* Spring Data JPA
* H2 Database
* Springdoc OpenAPI (Swagger)

---

## How to Run the Project

1. Clone or extract the project
2. Navigate to the project directory
3. Run the application

```
mvn spring-boot:run
```

Or run the `WalletApiApplication` class from your IDE.

The server will start on:

```
http://localhost:8080
```

---

## Swagger API Documentation

After starting the application, open:

```
http://localhost:8080/swagger-ui/index.html
```

Swagger UI allows you to test all endpoints interactively.

---

## API Endpoints

### Create Wallet

```
POST /wallets
```

Example:

```
/wallets?userId=user123
```

---

### Fund Wallet

```
POST /wallets/{id}/fund
```

Body:

```json
{
  "amount": 500
}
```

---

### Debit Wallet

```
POST /wallets/{id}/debit
```

Body:

```json
{
  "amount": 200
}
```

---

### Get Wallet Details

```
GET /wallets/{id}
```

---

## Business Rules Implemented

* Wallet must exist before funding or debiting
* Transaction amount must be greater than zero
* Wallet cannot be debited beyond available balance
* Meaningful HTTP responses returned for errors

---

## Design Decisions / Assumptions

* Wallet balances use **BigDecimal** to avoid floating-point precision errors.
* Wallet IDs are generated using **UUID**.
* Data persistence uses **H2 in-memory database** for simplicity.
* Validation is handled using **Jakarta Validation annotations**.

---

## H2 Database Console

Available at:

```
http://localhost:8080/h2-console
```

Connection settings:

```
JDBC URL: jdbc:h2:mem:walletdb
Username: sa
Password: (empty)
```
