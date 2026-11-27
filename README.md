# Issue Tracker

A REST API application built using Java, Spring Boot, and PostgreSQL.

## Description

Issue Tracker is a backend application that helps users create, view, update, and delete issues.

It provides REST APIs for managing issues and uses PostgreSQL to store data.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST API
- Postman

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/issues` | Get all issues |
| GET | `/api/issues/{id}` | Get issue by ID |
| POST | `/api/issues` | Create a new issue |
| PUT | `/api/issues/{id}` | Update an issue |
| DELETE | `/api/issues/{id}` | Delete an issue |

## Validation and Error Handling

- Issue title is required.
- Returns HTTP 400 Bad Request for invalid input.
- Returns HTTP 404 Not Found when an issue does not exist.

## Database

This project uses PostgreSQL as its database.

Issues are stored with the following fields:
- ID
- Title
- Description
- Status
- Priority
- Created At

## How to Run

1. Clone this repository.
2. Open the project in VS Code.
3. Configure PostgreSQL in `application.properties`.
4. Run the application using:

```bash
./mvnw spring-boot:run

## Author

Developed as a backend development portfolio project.