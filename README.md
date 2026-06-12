# Spring Security JWT Authentication System

## Overview

This project is a secure authentication and authorization system built using Spring Boot, Spring Security, JWT (JSON Web Token), Spring Data JPA, and MySQL.

The application provides user registration and login functionality with encrypted passwords and token-based authentication. JWT is used to secure APIs and manage authenticated user sessions without storing session data on the server.

---

## Features

* User Registration (Signup)
* User Login (Authentication)
* Password Encryption using BCrypt
* JWT Token Generation
* Role-Based User Management
* Spring Security Integration
* MySQL Database Connectivity
* RESTful API Architecture
* JPA/Hibernate ORM Support

---

## Technologies Used

### Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* JWT (JSON Web Token)
* Maven

### Database

* MySQL

### Development Tools

* IntelliJ IDEA
* Postman
* Git & GitHub

---

## Project Structure

src/main/java

├── config

├── controller

├── dto

├── entity

├── repository

├── security

├── service

└── SpringSecurityApplication.java

---

## Security Features

* Passwords are stored in encrypted format using BCryptPasswordEncoder.
* JWT tokens are generated after successful authentication.
* Unauthorized requests are blocked by Spring Security.
* Stateless authentication mechanism.

---

## Future Enhancements

* Refresh Token Implementation
* Role-Based Authorization (ADMIN/USER)
* Email Verification
* Password Reset Functionality
* API Documentation using Swagger
* Docker Deployment
* CI/CD Integration
