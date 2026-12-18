# Project 3 — Employee Management System with JWT

Spring Boot employee management API. Run with `mvn spring-boot:run`; it uses port `8082` and database `employee_db`. Roles are `ADMIN`, `HR`, and `EMPLOYEE`. Public endpoints are register/login; employee management requires JWT and role checks.

Endpoints: `POST /api/auth/register`, `POST /api/auth/login`, `POST|GET|PUT /api/employees` for ADMIN/HR, `GET /api/employees/me` for EMPLOYEE, and `PATCH /api/employees/{id}/deactivate` for ADMIN/HR.
