# Blog Application - Spring Boot REST API

A comprehensive blog application built with Spring Boot that provides RESTful APIs for managing posts, categories, comments, and user authentication with JWT security.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.3.5**
- **Spring Security** (authentication & authorization)
- **Spring Data JPA**
- **PostgreSQL** database
- **JWT** JSON Web Tokens for authentication
- **Lombok** Reduced boilerplate code
- **ModelMapper** (Object mapping)
- **SpringDoc OpenAPI** (API documentation)

## 🌍 Environment Variables

These must be set before running the application:

| Variable | Value |
|----------|-------|
| DB_USERNAME | Database username (default: postgres)
| DB_PASS | Database password (default: 12345)
| AWS_DB_USERNAME | AWS RDS username |
| AWS_DB_PASSWORD | AWS RDS password |

## 📚 Swagger Documentation


## 📦 Key Dependencies

- **Spring Boot Starter Security** – Secure API endpoints with JWT and role-based access
- **Spring Security Data** – Integrates Spring Security with Spring Data
- **PostgreSQL Driver** – Connect with PostgreSQL database
- **Spring Boot Starter Mail** – Email notifications
- **Spring Boot Starter Freemarker** – Template engine for emails and views
- **JSON Web Tokens (jjwt)** – Token-based authentication
- **JasperReports & JasperReports PDF** – Dynamic PDF report generation
- **Stripe Java SDK** – Payment gateway integration

### 🔑 Features

## Core Functionality
- **Post Management** - Create, read, update, and delete blog posts
- **Category Management** - Organize posts into categories
- **Comment System** - Users can comment on posts
- **User Authentication** - JWT-based authentication and authorization
- **Role-based Access Control** - Admin and user roles with different permissions
- **Post Revision History** - Track changes to posts over time
- **Search Functionality** - Search posts by keywords
- **Pagination & Sorting** - Efficient data retrieval for posts

## Security Features
- **JWT token-based authentication**
- **Spring Security integration**
- **Role-based authorization**
- **Secure password storage**
- **IP tracking for login attempts**

## API Documentation
- **OpenAPI 3.0 documentation with Swagger UI**
- **Detailed API descriptions and response codes**
- **Swagger UI**: http://localhost:8080/swagger-ui.html

## ⚙️ Configuration

The application uses Spring Profiles (dev, prod). By default, it runs in dev.

## 📄 AUTHOR
- **Email : moazatef435@gmail.com**
