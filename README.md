# Library Management System (Spring Boot, Java 17)

Demonstrates OOP principles (encapsulation, inheritance, polymorphism, abstraction), REST APIs, and JPA/Hibernate with MySQL.

## Tech Stack
- Java 17, Spring Boot 3.x, Maven
- Spring Web, Spring Data JPA, Validation, Lombok, MySQL Driver

## Run
1. Configure `src/main/resources/application.properties` (MySQL URL, username, password).
2. Run:
```bash
mvn clean spring-boot:run
```

## API
- POST `/api/users`
- GET `/api/users/{id}/borrows`
- POST `/api/books`
- PUT `/api/books/{id}`
- DELETE `/api/books/{id}`
- GET `/api/books`
- GET `/api/books/search?title=..&author=..`
- POST `/api/borrow/{bookId}` body `{ "userId": 1 }`
- POST `/api/return/{bookId}` body `{ "userId": 1 }`

## OOP Notes
- `AdminUser` extends `User` (JOINED)
- Service interfaces and `RegistrationStrategy` for abstraction/polymorphism
