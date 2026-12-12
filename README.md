<div align="center">

# 🎓 Student Management REST API
### A RESTful Student Management Application Using Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.5-6DB33F?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)
![Postman](https://img.shields.io/badge/API_Testing-Postman-FF6C37?logo=postman)

**Create · Read · Update · Delete**

A beginner-friendly REST API for managing student records with Java 17, Spring Boot, Spring Web, Maven and Postman.

</div>

---

## 📚 Table of Contents
- [Project Overview](#-project-overview)
- [Objectives](#-objectives)
- [Technology Stack](#-technology-stack)
- [Features](#-features)
- [REST API Endpoints](#-rest-api-endpoints)
- [Sample JSON](#-sample-json)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Installation and Run](#-installation-and-run)
- [Postman Testing](#-postman-testing)
- [HTTP Status Codes](#-http-status-codes)
- [Screenshots](#-screenshots)
- [Data Storage](#-data-storage)
- [Learning Outcomes](#-learning-outcomes)
- [Submission Checklist](#-submission-checklist)

## 📖 Project Overview
The **Student Management REST API** is a Java web application developed using Spring Boot. It provides five REST endpoints to manage student information through standard HTTP methods.

The application supports the four fundamental CRUD operations:
- **Create:** Add a new student.
- **Read:** Retrieve all students or find a student by ID.
- **Update:** Modify an existing student's information.
- **Delete:** Remove a student record.

Student records are stored temporarily in an in-memory `ConcurrentHashMap`. A database is not required for this assignment.

## 🎯 Objectives
1. Create and configure a Spring Boot application using Maven.
2. Understand the fundamentals of RESTful web services.
3. Develop REST API endpoints using `@RestController`.
4. Handle HTTP requests using `POST`, `GET`, `PUT` and `DELETE`.
5. Implement CRUD operations for student records.
6. Test REST API endpoints using Postman.

## 🧰 Technology Stack
| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.4.5 | Application framework |
| Spring Web | REST API development |
| Spring Boot Validation | Request validation |
| Maven | Build and dependency management |
| Postman | API testing |
| IntelliJ IDEA | Development environment |
| ConcurrentHashMap | In-memory data storage |

## ✨ Features
| Feature | Description |
|---|---|
| Add Student | Create a record containing ID, name, email, department and semester. |
| View All Students | Retrieve all available student records. |
| View Student by ID | Find a student using a specific ID. |
| Update Student | Modify an existing student's details. |
| Delete Student | Remove a student by ID. |
| Input Validation | Check required fields, positive ID and valid email. |
| HTTP Responses | Return suitable status codes for successful and unsuccessful requests. |

## 🌐 REST API Endpoints
**Base URL:** `http://localhost:8080`

| No. | Method | Endpoint | Description | Success Status |
|:--:|---|---|---|---|
| 1 | `POST` | `/api/students` | Add a student | `201 Created` |
| 2 | `GET` | `/api/students` | Get all students | `200 OK` |
| 3 | `GET` | `/api/students/{id}` | Get student by ID | `200 OK` |
| 4 | `PUT` | `/api/students/{id}` | Update student | `200 OK` |
| 5 | `DELETE` | `/api/students/{id}` | Delete student | `204 No Content` |

### 1. Add Student — POST
`POST http://localhost:8080/api/students`

Request body:
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

Expected response (`201 Created`):
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

### 2. View All Students — GET
`GET http://localhost:8080/api/students`

Returns a JSON array containing all available student records.

### 3. View Student by ID — GET
`GET http://localhost:8080/api/students/101`

Returns the student with ID `101`. If the ID does not exist, the API returns `404 Not Found`.

### 4. Update Student — PUT
`PUT http://localhost:8080/api/students/101`

Request body:
```json
{
  "id": 101,
  "name": "Rahim Ahmed Updated",
  "email": "rahim.updated@gmail.com",
  "department": "CSE",
  "semester": "6th"
}
```
The ID in the URL identifies the record. The application retains that URL ID for the updated student.

### 5. Delete Student — DELETE
`DELETE http://localhost:8080/api/students/101`

Deletes the record with ID `101`. A successful deletion returns `204 No Content`.

## 🧩 Sample Student Data
| ID | Name | Email | Department | Semester |
|---:|---|---|---|---|
| 101 | Rahim Ahmed | rahim@gmail.com | CSE | 5th |
| 102 | Karim Hasan | karim@gmail.com | ICT | 3rd |
| 103 | Nusrat Jahan | nusrat@gmail.com | CSE | 7th |

These are sample values for testing. Add records individually using the POST endpoint; they are not preloaded.

## 🏗️ Architecture
```text
       ┌────────────────────┐
       │      Postman       │
       │   HTTP Requests    │
       └─────────┬──────────┘
                 ▼
       ┌────────────────────┐
       │ StudentController  │
       │   REST Endpoints   │
       └─────────┬──────────┘
                 ▼
       ┌────────────────────┐
       │   StudentService   │
       │     CRUD Logic     │
       └─────────┬──────────┘
                 ▼
       ┌────────────────────┐
       │ ConcurrentHashMap  │
       │  In-memory Store   │
       └────────────────────┘
```

| Component | Responsibility |
|---|---|
| `StudentManagementApplication` | Starts the Spring Boot application. |
| `Student` | Defines student attributes. |
| `StudentController` | Handles HTTP requests and responses. |
| `StudentService` | Implements CRUD business logic. |
| `application.properties` | Application configuration. |

## 📁 Project Structure
```text
StudentManagement/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentmanagement/
│   │   │   ├── StudentManagementApplication.java
│   │   │   ├── controller/StudentController.java
│   │   │   ├── model/Student.java
│   │   │   └── service/StudentService.java
│   │   └── resources/application.properties
│   └── test/
├── screenshots/
│   ├── 01-add-student.png
│   ├── 02-view-all-students.png
│   ├── 03-view-student-by-id.png
│   ├── 04-update-student.png
│   └── 05-delete-student.png
├── pom.xml
├── README.md
└── ASSIGNMENT-REPORT.md
```

## 🚀 Installation and Run

### Prerequisites
- JDK 17 or later
- IntelliJ IDEA
- Maven (or IntelliJ's integrated Maven support)
- Postman

### Run in IntelliJ IDEA
1. Extract the project ZIP.
2. Open IntelliJ IDEA and select **File → Open**.
3. Select the `StudentManagement` folder containing `pom.xml`.
4. Set the Project SDK to **JDK 17** or later.
5. Allow IntelliJ to import Maven dependencies.
6. Open `StudentManagementApplication.java`.
7. Click the green **Run** icon beside the `main()` method.
8. Wait for the application to start on port `8080`.

The API base URL is `http://localhost:8080`.

### Run using Maven
From the project directory, execute:
```bash
mvn spring-boot:run
```
Stop the application using the Stop button in IntelliJ IDEA or `Ctrl + C` in the terminal.

## 🧪 Postman Testing
Run the application before sending requests. Test the endpoints in this order:

| Step | Method | URL | Purpose |
|:--:|---|---|---|
| 1 | POST | `http://localhost:8080/api/students` | Add student 101 |
| 2 | GET | `http://localhost:8080/api/students` | View all records |
| 3 | GET | `http://localhost:8080/api/students/101` | View student 101 |
| 4 | PUT | `http://localhost:8080/api/students/101` | Update student 101 |
| 5 | DELETE | `http://localhost:8080/api/students/101` | Delete student 101 |

For POST and PUT requests:
1. Select **Body** in Postman.
2. Choose **raw**.
3. Select **JSON**.
4. Paste the relevant JSON request body.
5. Click **Send** and inspect the response and status.

## 📡 HTTP Status Codes
| Code | Meaning | Scenario |
|---|---|---|
| `200 OK` | Request successful | GET or PUT succeeds |
| `201 Created` | Resource created | POST succeeds |
| `204 No Content` | Resource deleted | DELETE succeeds |
| `400 Bad Request` | Invalid input | Validation fails |
| `404 Not Found` | Record not found | Requested student ID does not exist |
| `409 Conflict` | Duplicate record | Student ID already exists |

## 📸 Screenshots
Capture your **own Postman screenshots** and save them in the `screenshots/` folder. Each screenshot should clearly show the HTTP method, request URL, response and status code.

### 1. Add Student — POST
`01-add-student.png`

<img width="560" height="410" alt="image" src="https://github.com/user-attachments/assets/fba3f7de-342b-4a4e-aade-fa01a21efbd9" />


### 2. View All Students — GET
`02-view-all-students.png`

![View All Students](screenshots/02-view-all-students.png)

### ### 3. View Student by ID — GET
`03-view-student-by-id.png`

![View Student by ID](screenshots/03-view-student-by-id.png)

### 4. Update Student — PUT
`04-update-student.png`

![Update Student](screenshots/04-update-student.png)

### 5. Delete Student — DELETE
`05-delete-student.png`

![Delete Student](screenshots/05-delete-student.png)

> **Important:** These image paths are placeholders. Add your real Postman screenshots before submission; do not use fabricated screenshots.

## 💾 Data Storage
This assignment permits an `ArrayList` or `HashMap` for storing student information. This project uses an in-memory **`ConcurrentHashMap<Long, Student>`**.

- No external database is required.
- Records are stored in application memory.
- Records can be created, read, updated and deleted while the application is running.
- **All records are cleared when the application stops or restarts.**
- This approach is suitable for this assignment's scope, but it is not permanent production storage.

## 🎓 Learning Outcomes
After completing this project, students should be able to:
- Create and configure a Spring Boot application.
- Understand RESTful web services.
- Develop REST endpoints using `@RestController`.
- Handle `POST`, `GET`, `PUT` and `DELETE` requests.
- Implement CRUD operations.
- Work with JSON request and response bodies.
- Use `ResponseEntity` and HTTP status codes.
- Test REST APIs using Postman.

## ✅ Assignment Submission Checklist
- [ ] Complete Spring Boot source code.
- [ ] Student model implementation.
- [ ] REST controller implementation.
- [ ] All five CRUD operations implemented.
- [ ] Postman test for adding a student.
- [ ] Postman test for viewing all students.
- [ ] Postman test for viewing a student by ID.
- [ ] Postman test for updating a student.
- [ ] Postman test for deleting a student.
- [ ] Five genuine Postman screenshots.
- [ ] Assignment report (2–3 pages).
- [ ] Final README.md included in the project.

---

<div align="center">

**Student Management REST API Using Spring Boot**

*Java Web Application Development · Practical Assignment*

</div>
