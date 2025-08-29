# Mini Loan Management System 

Added:
- BCrypt password hashing for registration.
- JWT-based authentication (token issued at login, required for protected endpoints).
- Spring Security configuration to accept and validate Bearer tokens.
- Frontend : register, login (store token), create loan, view loan list, pay EMI.
- CORS enabled for ease of testing.

## Requirements
- Java 8 (1.8)
- Maven
- Node.js + npm
- MySQL (running on localhost:3306)
- Redis (running on 6379)

## Setup

1. Import SQL
   - Run `database.sql` in your MySQL to create the schema and tables.

2. Backend
   - Edit `backend/src/main/resources/application.properties` to set your MySQL username/password.
   - Build & run:
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```
   Backend will run on http://localhost:8080

3. Frontend
   ```bash
   cd frontend
   npm install
   npm start
   ```
   Frontend will run on http://localhost:3000

## Usage notes
- Register via frontend or `POST /api/auth/register` with JSON `{{ "username":"u", "password":"p", "email":"e" }}`
- Login via frontend or `POST /api/auth/login` to receive a JWT token string.
- Include `Authorization: Bearer <token>` header when calling protected endpoints (`/api/loans`, `/api/payments/...`).



