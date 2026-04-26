# 📋 Task Manager REST API

A fully working **Spring Boot 3** REST API for managing tasks, built with Maven and an H2 in-memory database. Zero external setup required — just run it!

---

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+

### Run the Application
```bash
mvn spring-boot:run
```

The server starts at **http://localhost:8080**

> 5 sample tasks are auto-loaded on startup.

### Run Tests
```bash
mvn test
```

---

## 📡 API Endpoints

### Base URL: `http://localhost:8080/api/tasks`

| Method   | Endpoint              | Description                  |
|----------|-----------------------|------------------------------|
| `GET`    | `/api/tasks`          | Get all tasks                |
| `GET`    | `/api/tasks/{id}`     | Get task by ID               |
| `POST`   | `/api/tasks`          | Create a new task            |
| `PUT`    | `/api/tasks/{id}`     | Update an existing task      |
| `DELETE` | `/api/tasks/{id}`     | Delete a task                |

### Query Parameters (GET /api/tasks)

| Param      | Values                        | Example                            |
|------------|-------------------------------|------------------------------------|
| `status`   | `TODO`, `IN_PROGRESS`, `DONE` | `?status=TODO`                     |
| `priority` | `LOW`, `MEDIUM`, `HIGH`       | `?priority=HIGH`                   |
| `search`   | any string                    | `?search=deploy`                   |

---

## 📦 Request / Response Examples

### Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot",
    "description": "Build a REST API",
    "priority": "HIGH"
  }'
```

### Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot",
    "description": "Done!",
    "status": "DONE",
    "priority": "HIGH"
  }'
```

### Filter by Status
```bash
curl http://localhost:8080/api/tasks?status=IN_PROGRESS
```

### Search Tasks
```bash
curl http://localhost:8080/api/tasks?search=deploy
```

---

## 🗄️ H2 Database Console

Browse the in-memory database at: **http://localhost:8080/h2-console**

| Field    | Value              |
|----------|--------------------|
| JDBC URL | `jdbc:h2:mem:taskdb` |
| Username | `sa`               |
| Password | *(leave blank)*    |

---

## 🏗️ Project Structure

```
taskmanager-api/
├── pom.xml
└── src/
    ├── main/java/com/example/taskmanager/
    │   ├── TaskManagerApplication.java   # Entry point
    │   ├── DataInitializer.java          # Seeds sample data
    │   ├── controller/
    │   │   └── TaskController.java       # REST endpoints
    │   ├── model/
    │   │   └── Task.java                 # JPA entity
    │   ├── repository/
    │   │   └── TaskRepository.java       # Data access layer
    │   ├── service/
    │   │   └── TaskService.java          # Business logic
    │   └── exception/
    │       ├── TaskNotFoundException.java
    │       └── GlobalExceptionHandler.java
    └── test/java/com/example/taskmanager/
        └── TaskServiceTest.java          # Unit tests
```

---

## 🛠️ Tech Stack

- **Spring Boot 3.2** — Framework
- **Spring Data JPA** — Database ORM
- **H2** — In-memory database (no setup!)
- **Bean Validation** — Request validation
- **JUnit 5 + Mockito** — Testing
- **Maven** — Build tool
