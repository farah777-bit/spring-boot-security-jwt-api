#🚀 Spring Boot Security JWT API
![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3-green)
![Security](https://img.shields.io/badge/SpringSecurity-JWT-orange)
![Build](https://img.shields.io/badge/build-Maven-red)
![Database](https://img.shields.io/badge/Database-PostgreSQL-blue)
Production-style REST API built with Spring Boot and Spring Security, implementing JWT-based authentication, role-based authorization, and clean layered architecture.
----------------------------
## Overview
This project demonstrates a secure backend system with authentication, authorization, and modular design following best practices used in real-world applications.
----------------------------
## Tech Stack
- Java 17
- Spring Boot
- Spring Security
- JWT (jjwt)
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok
----------------------------
## Key Features
- JWT Authentication (Login / Register)
- Role-based Authorization
- Secure REST API
- Layered Architecture (Controller → Service → Repository)
- DTO Pattern
- Global Exception Handling
- Custom Security Filter
------------------------------
## Architecture
Controller → Service → Repository → Database
DTOs
Global Exception Handling
Security Layer (JWT)
------------------------------
## Modules
- Auth: Register & Login
- Category: CRUD operations
- Product: CRUD operations
- Review: CRUD operations
- Security: JWT + Spring Security
------------------------------
## Security
Stateless authentication using JWT, custom filter, protected endpoints, centralized unauthorized handling.
-----------------------------
## Running the Project
```bash
git clone https://github.com/farah777-bit/spring-boot-security-jwt-api.git
cd spring-boot-security-jwt-api
mvn clean install
mvn spring-boot:run
```
------------------------------
## Configuration
Update database settings in src/main/resources/application.properties
------------------------------
## API Usage
```bash
Authorization: Bearer <JWT_token>
```
-------------------------------
## Highlights
Real-world backend structure, clean separation of concerns, ready for scaling, suitable for portfolio.
------------------------------
## API Screenshots

### Register - POST /api/auth/register
<img width="675" height="543" alt="register" src="https://github.com/user-attachments/assets/0e7e340a-62cc-43ea-9354-7ee51638db16" />

### Login - POST /api/auth/login
<img width="868" height="562" alt="login" src="https://github.com/user-attachments/assets/c9d012a4-2477-4f86-ad8e-58343cafc979" />

### Get All Products (Authorized)
<img width="937" height="584" alt="getall" src="https://github.com/user-attachments/assets/25a8d54d-242a-49cd-b023-2220609b4855" />

------------------------------
## Author
Farah – Full Stack Developer
