# Spring Boot Blog REST API

A secure, production‑ready REST API for a blog platform built with **Spring Boot 3**, **Spring Security 6**, and **JPA/Hibernate**.

---

## 🚀 Features

- **Spring Boot 3** – modern, auto‑configured, embedded Tomcat.
- **Spring Security 6** – Basic Authentication with `BCryptPasswordEncoder`.
- **Role‑Based Access Control** – `USER` (read) and `ADMIN` (create/update/delete).
- **JPA / Hibernate** – PostgreSQL/MySQL ready with `@OneToMany` relationships.
- **Custom JSON Error Responses** – clean, consistent errors for `401`, `403`, and `404`.
- **Global Exception Handling** – `@ControllerAdvice` with `ResponseEntityExceptionHandler`.
- **DTOs & ModelMapper** – clean separation between API and domain models.
- **Jakarta Validation** – `@Valid` with `@NotEmpty`, `@Size`.

---

## 📦 Tech Stack

| Layer | Technology |
|-------|------------|
| Framework | Spring Boot 3.5.x |
| Security | Spring Security 6 |
| ORM | Spring Data JPA / Hibernate |
| DB | MySQL (configurable) |
| Object Mapping | ModelMapper |
| Validation | Jakarta Validation |
| Build Tool | Maven |

---

## 🔐 Security Overview

- **Authentication**: HTTP Basic Auth
- **Password Encoding**: `BCryptPasswordEncoder`
- **Authorization**:
  - `GET /api/posts/**` – authenticated users (USER or ADMIN)
  - `POST /api/posts` – ADMIN only
  - `PUT /api/posts/{id}` – ADMIN only
  - `DELETE /api/posts/{id}` – ADMIN only

### Test Credentials

| Username | Password | Role |
|----------|----------|------|
| `Erioluwa` | `password` | `USER` |
| `Erioluwa2` | `password` | `ADMIN` |

---

## 📌 API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| `POST` | `/api/posts` | ADMIN |
| `GET` | `/api/posts` | USER / ADMIN |
| `GET` | `/api/posts/{id}` | USER / ADMIN |
| `PUT` | `/api/posts/{id}` | ADMIN |
| `DELETE` | `/api/posts/{id}` | ADMIN |
| `POST` | `/api/posts/{postId}/comments` | USER / ADMIN |
| `GET` | `/api/posts/{postId}/comments` | USER / ADMIN |
| `PUT` | `/api/posts/{postId}/comments/{commentId}` | USER / ADMIN |
| `DELETE` | `/api/posts/{postId}/comments/{commentId}` | USER / ADMIN |

---

## 🛠️ Getting Started

### Prerequisites

- JDK 17+
- MySQL (or any relational DB)
- Maven

### Steps

1. **Clone the repo**

   ```bash
   git clone https://github.com/your-username/spring-boot-blog-api.git
   cd spring-boot-blog-api
