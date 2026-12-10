# Issue Tracker Application

A secure, RESTful Issue Tracking System built using **Java, Spring Boot, Spring Security, and PostgreSQL**. This application allows authenticated users to manage their issues with filtering, sorting, and pagination.

## Project Overview

The Issue Tracker is a backend application designed to manage software development issues. It provides REST APIs with JWT-based authentication, role-based authorization, and user-specific issue management.

## Features

- **Issue Management:** Create, read, update, and delete issues.
- **JWT Authentication:** Secure API access using JSON Web Tokens.
- **Password Encryption:** Passwords protected using BCrypt.
- **Role-Based Authorization:** Supports USER and ADMIN roles.
- **User-Specific Access:** Users can manage their own issues.
- **Status Filtering:** Filter issues by status (OPEN, CLOSED, etc.).
- **Priority Filtering:** Filter issues by HIGH, MEDIUM, and LOW priority.
- **Combined Filtering:** Filter by status and priority together.
- **Pagination:** Retrieve issues in manageable pages.
- **Sorting:** Sort issues by creation date, priority, and title.
- **DTO Implementation:** Uses response DTOs to control API output.
- **Input Validation:** Validates incoming issue data.
- **API Documentation:** Interactive Swagger UI documentation.
- **Testing:** Unit tests and integration tests.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| JWT | Token-based authentication |
| BCrypt | Password encryption |
| Maven | Build and dependency management |
| JUnit 5 | Testing |
| Mockito | Unit testing |
| MockMvc | Integration testing |
| Swagger / OpenAPI | API documentation |
| Postman | API testing |
| Git and GitHub | Version control |

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/issues` | Get authenticated user's issues |
| GET | `/api/issues/{id}` | Get issue by ID |
| POST | `/api/issues` | Create a new issue |
| PUT | `/api/issues/{id}` | Update an issue |
| DELETE | `/api/issues/{id}` | Delete an issue |

All issue endpoints require authentication.

## Filtering, Sorting and Pagination

### Filter by status

`GET /api/issues?status=OPEN`

### Filter by priority

`GET /api/issues?priority=HIGH`

### Combined filtering

`GET /api/issues?status=OPEN&priority=HIGH`

### Pagination

`GET /api/issues?page=0&size=5`

### Sort by creation date

`GET /api/issues?sort=createdAt,desc`

### Sort by priority

`GET /api/issues?sort=priority,asc`

### Sort alphabetically

`GET /api/issues?sort=title,asc`

### Combine filtering, sorting and pagination

`GET /api/issues?status=OPEN&priority=HIGH&page=0&size=5&sort=createdAt,desc`

## Database

This project uses PostgreSQL.

Issue records contain:

- ID
- Title
- Description
- Status
- Priority
- Created At
- Associated User

Database configuration is maintained in:

`src/main/resources/application.properties`

Configure your own PostgreSQL database credentials before running the application. Do not commit passwords or secret keys to GitHub.

## How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/aravindpatnana/issue-tracker.git
```

### 2. Open the project directory

```bash
cd issue-tracker
```

### 3. Configure PostgreSQL

Create a PostgreSQL database and configure its connection details in `application.properties`.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

### 5. Run tests

On Windows:

```powershell
.\mvnw.cmd clean test
```

On Linux or macOS:

```bash
./mvnw clean test
```
## Frontend

The application includes a React frontend built using Vite.

### Frontend Technologies
- React
- JavaScript
- HTML
- CSS
- Vite

### Run the Frontend

1. Open a new terminal.
2. Navigate to the frontend folder:
   `cd frontend`
3. Install dependencies:
   `npm install`
4. Start the frontend:
   `npm run dev`
5. Open http://localhost:5173/

Make sure the Spring Boot backend is running on port 8080.

## Swagger API Documentation

After starting the application, open:

`http://localhost:8080/swagger-ui/index.html`

Swagger UI allows developers to explore and test the available REST API endpoints.

For protected endpoints, authenticate using a valid Bearer JWT token.

## Testing

The project includes:

- Unit tests using JUnit 5 and Mockito.
- Integration tests using Spring Boot Test and MockMvc.
- API testing using Postman.

Run all automated tests using Maven:

```bash
.\mvnw.cmd clean test
```

## GitHub Repository

[Issue Tracker – GitHub](https://github.com/aravindpatnana/issue-tracker)

## Author

Developed as a software development portfolio project to demonstrate Java backend development, Spring Boot, REST APIs, database integration, and application security.
