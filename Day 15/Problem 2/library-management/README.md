# Library Management System with JWT

Run from this folder with `mvn spring-boot:run`. The API uses port `8081` so it can run beside Project 1. Register and login are public; books require a Bearer token; book administration requires `ADMIN`; borrowing requires an authenticated member.

Endpoints: `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/books`, `GET /api/books/{id}`, `POST|PUT|DELETE /api/books...`, `POST /api/borrowings/{bookId}`, `PATCH /api/borrowings/{id}/return`.
