# JIRA-like Application - Backend

## Overview
Spring Boot backend API for a JIRA-like issue tracking application.

## Prerequisites
- Java 17+
- Gradle 8.5+ (or use provided wrapper)
- MySQL 8.0+

## Setup Instructions

### 1. Database Setup
```bash
# Create database
CREATE DATABASE jira_db;
```

### 2. Configuration
Update `application.yml` with your database credentials:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jira_db?useSSL=false&serverTimezone=UTC
    username: your_username
    password: your_password
```

### 3. Build
```bash
# Using Gradle wrapper (recommended)
./gradlew clean build

# Or using Gradle if installed
gradle clean build
```

### 4. Run
```bash
# Using Gradle wrapper
./gradlew bootRun

# Or using Gradle if installed
gradle bootRun
```

The API will be available at `http://localhost:8080/api`

## API Documentation
Once the application is running, Swagger UI is available at:
`http://localhost:8080/api/swagger-ui.html`

## Key Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Projects
- `GET /api/projects` - Get all projects
- `POST /api/projects` - Create project
- `GET /api/projects/{projectId}` - Get project
- `PUT /api/projects/{projectId}` - Update project
- `DELETE /api/projects/{projectId}` - Delete project

### Issues
- `GET /api/issues/{issueId}` - Get issue
- `POST /api/issues` - Create issue
- `PUT /api/issues/{issueId}` - Update issue
- `PATCH /api/issues/{issueId}/assign/{userId}` - Assign issue
- `PATCH /api/issues/{issueId}/status/{status}` - Change status

### Sprints
- `GET /api/sprints/{sprintId}` - Get sprint
- `POST /api/sprints` - Create sprint
- `PUT /api/sprints/{sprintId}` - Update sprint
- `PATCH /api/sprints/{sprintId}/status/{status}` - Change status

### Boards
- `GET /api/boards/{boardId}` - Get board
- `POST /api/boards` - Create board
- `GET /api/boards/{boardId}/with-issues` - Get board with issues

## Architecture
- **Controller**: REST API endpoints
- **Service**: Business logic
- **Repository**: Data access layer
- **Entity**: JPA entities
- **DTO**: Data transfer objects
- **Security**: JWT authentication

## Testing
```bash
# Using Gradle wrapper
./gradlew test

# Or using Gradle if installed
gradle test
```
