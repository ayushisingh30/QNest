# QNest

QNest is a backend application for managing and accessing Previous Year Questions (PYQs). It provides secure authentication, role-based access control, and APIs for managing, searching, and filtering questions.

## Features

- User registration and login
- JWT-based authentication
- Role-based authorization
- STUDENT and ADMIN roles
- Create Previous Year Questions (ADMIN)
- Update Previous Year Questions (ADMIN)
- Delete Previous Year Questions (ADMIN)
- View all questions
- View a question by ID
- Search questions by subject
- Filter questions by year
- Filter questions by semester
- Filter questions by exam type
- Request validation
- Global exception handling
- Swagger/OpenAPI API documentation
- PostgreSQL database integration

## Tech Stack

- Java 25
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- PostgreSQL
- Maven
- Swagger / OpenAPI

## Project Structure

```text
src/main/java/com/qnest/QNest
│
├── controller
│   ├── AuthController.java
│   └── QuestionController.java
│
├── dto
│   ├── AuthResponse.java
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   └── QuestionRequest.java
│
├── entity
│   ├── Question.java
│   ├── Role.java
│   └── User.java
│
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
│
├── repository
│   ├── QuestionRepository.java
│   └── UserRepository.java
│
├── security
│   ├── JwtAuthenticationFilter.java
│   └── SecurityConfig.java
│
├── service
│   ├── AuthService.java
│   ├── JwtService.java
│   └── QuestionService.java
│
└── QNestApplication.java