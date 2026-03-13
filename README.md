🔐 JWT Security Implementation using Spring Boot

A complete Spring Boot + Spring Security + JWT Authentication project demonstrating secure REST API authentication and authorization using JSON Web Tokens (JWT).

This project shows how to build a stateless authentication system where users authenticate using credentials and receive a JWT token that is used to access protected APIs. JWT tokens contain encoded user claims and are digitally signed so they cannot be modified without detection.

🚀 Features

✅ User Registration API
✅ Secure Password Encryption using BCrypt
✅ JWT Token Generation after Login
✅ JWT Token Validation using Spring Security Filter
✅ Role Based Authorization (ADMIN / USER)
✅ Secure REST APIs with Spring Security 6
✅ Stateless Authentication (No Session Storage)

🧠 What is JWT?

JWT (JSON Web Token) is a secure method for transmitting information between parties as a JSON object. A JWT contains three parts:

Header.Payload.Signature

Header → Token type & signing algorithm

Payload → Claims (user information)

Signature → Ensures token integrity and authenticity

Example JWT token:

eyJhbGciOiJIUzI1NiJ9
.
eyJzdWIiOiJ1c2VyIiwiaWF0IjoxNjg0MjE2NDM5LCJleHAiOjE2ODQyMjAwMzk
.
QxYhZf3T...

| Technology      | Description                    |
| --------------- | ------------------------------ |
| Java            | Programming Language           |
| Spring Boot     | Backend Framework              |
| Spring Security | Authentication & Authorization |
| JWT             | Token based authentication     |
| JPA / Hibernate | Database ORM                   |
| MySQL           | Database                       |
| Lombok          | Reduce boilerplate code        |
| Maven           | Dependency management          |
JWT_Security3
│
├── controller
│     └── WorkerController.java
│
├── entity
│     └── Worker.java
│
├── repository
│     └── WorkerRepo.java
│
├── service
│     ├── ServiceImpl.java
│     └── Service2.java
│
├── security
│     ├── JWTUtil.java
│     ├── JWTFilter.java
│     └── SecurityConfig.java
│
└── application.properties
User Login
   │
   ▼
Spring Security Authentication
   │
   ▼
JWT Token Generated
   │
   ▼
Client stores JWT Token
   │
   ▼
Client sends token in header
Authorization: Bearer <token>
   │
   ▼
JWT Filter validates token
   │
   ▼
Access Protected API
🔐 Security Features

✔ Password hashing using BCryptPasswordEncoder
✔ Token expiration support
✔ Signature validation using secret key
✔ Role-based authentication
✔ Stateless security architecture

