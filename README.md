# bs-order-service

BookStore Order Service – a Spring Boot WebFlux REST API for managing book orders.

[![Commit Stage](https://github.com/vb-book-shop/bs-order-service/actions/workflows/commit-stage.yml/badge.svg)](https://github.com/vb-book-shop/bs-order-service/actions/workflows/commit-stage.yml)

## 🛠 Tech Stack

- **Java 25**
- **Spring Boot 4.2.0**
- **Spring WebFlux** (Reactive REST API)
- **Spring Data R2DBC** (Reactive database access)
- **Spring WebClient** (Inter-service communication)
- **Spring Validation**
- **Flyway** (Database migrations)
- **PostgreSQL** (Database)
- **Maven**

## 🚀 Getting Started

### Prerequisites

- Java 25
- Maven
- PostgreSQL (running locally or accessible via network)

### Database Setup

1. Create a PostgreSQL database named `bookstore_order_db`.
2. Update the database connection details in `src/main/resources/application.yml`.

Example configuration:

```yaml
spring:
  r2dbc:
    username: your_username
    password: your_password
    url: r2dbc:postgresql://localhost:5432/bookstore_order_db
  flyway:
    user: ${spring.r2dbc.username}
    password: ${spring.r2dbc.password}
    url: jdbc:postgresql://localhost:5432/bookstore_order_db
```
