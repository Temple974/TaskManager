# ✅ TaskManager API

REST API for task management built with Spring Boot and JWT authentication.

Each user has access only to their own tasks.

---

## ✨ Features

- User registration
- JWT authentication
- Create tasks
- Update tasks
- Delete tasks
- View all user tasks
- View task by ID
- Filter tasks by status
- Input validation

---

## 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok
- Jakarta Validation

---

## 🔐 Authentication

### Register

```
POST /auth/register
```

### Login

```
POST /auth/login
```

Returns JWT token.

```
Authorization: Bearer <token>
```

---

## 📋 Task Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /tasks | Get all tasks |
| GET | /tasks/{id} | Get task by ID |
| POST | /tasks | Create task |
| PUT | /tasks/{id} | Update task |
| DELETE | /tasks/{id} | Delete task |
| GET | /tasks?status=TODO | Filter tasks by status |

---

## 🚀 Running

```bash
git clone <repository-url>

cd TaskManager

./mvnw spring-boot:run
```

Application:

```
http://localhost:8080
```

---

## 📌 Future Improvements

- Docker support
- Swagger/OpenAPI
- Pagination
- Sorting
- Task deadlines
- File attachments

---

## 👨‍💻 Author

Nikita
