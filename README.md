# Task Manager Application

## Project Description
A web-based Task Manager application developed using Java Spring Boot and PostgreSQL.

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Thymeleaf
- HTML, CSS, Bootstrap
- Maven
- Postman

## Features
- Create Task
- View All Tasks
- Update Task
- Delete Task
- Search Task by Title
- Filter Tasks by Status
- Filter Tasks by Priority
- Input Validation

## Task Details
- Title
- Description
- Status
- Priority
- Due Date

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/tasks | Create Task |
| GET | /api/tasks | Get All Tasks |
| GET | /api/tasks/{id} | Get Task by ID |
| PUT | /api/tasks/{id} | Update Task |
| DELETE | /api/tasks/{id} | Delete Task |
| GET | /api/tasks/search | Search Tasks |

## Database
PostgreSQL

Database Name: task_manager_db

## How to Run
1. Open the project in Spring Tool Suite.
2. Configure PostgreSQL in application.properties.
3. Create database task_manager_db.
4. Run TaskManagerApplication.java.
5. Open http://localhost:8089 in your browser.

## Developer
Divya Lande