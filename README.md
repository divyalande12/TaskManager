
# Task Manager Application

A web-based Task Manager application developed using Java, Spring Boot, Thymeleaf, and PostgreSQL.

## Project Description

The Task Manager application helps users create, manage, update, delete, search, and filter tasks through a user-friendly web interface and REST APIs.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Spring MVC
- Thymeleaf
- PostgreSQL
- Maven
- HTML5, CSS3, Bootstrap
- Postman

## Features

- Create new tasks
- View all tasks
- Update existing tasks
- Delete tasks
- Search tasks by title
- Filter tasks by status
- Filter tasks by priority
- Task validation
- RESTful API integration
- PostgreSQL database integration

## Task Fields

- Title
- Description
- Status
- Priority
- Due Date

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| GET | `/api/tasks/search` | Search and filter tasks |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Database Configuration

The application uses PostgreSQL.

Create a database named:

`task_manager_db`

Configure the database password using the `DB_PASSWORD` environment variable.

## How to Run the Project

1. Clone the repository:

   `git clone https://github.com/divyalande12/TaskManager.git`

2. Open the project in Spring Tool Suite or Eclipse.

3. Configure PostgreSQL and the `DB_PASSWORD` environment variable.

4. Update Maven dependencies.

5. Run `TaskManagerApplication.java`.

6. Open the application:

   `http://localhost:8089`

## Project Structure

```text
TaskManager
 ├── src/main/java
 │    └── com.divya.reservation
 │         ├── controller
 │         ├── entity
 │         ├── exception
 │         ├── repository
 │         └── service
 │
 ├── src/main/resources
 │    ├── templates
 │    └── application.properties
 │
 ├── src/test
 ├── pom.xml
 └── README.md
```

## Author

Divya Lande

GitHub: https://github.com/divyalande12
