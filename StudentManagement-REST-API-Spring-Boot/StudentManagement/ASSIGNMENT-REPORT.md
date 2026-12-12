# Assignment Report: Student Management REST API Using Spring Boot

**Student Name:** [Your name]  
**Student ID:** [Your ID]  
**Department:** [Your department]  
**Course:** [Course title/code]  
**Submitted To:** [Teacher's name]  
**Date:** [Submission date]

## 1. Introduction
This assignment develops a Student Management REST API using Java and Spring Boot. It performs Create, Read, Update and Delete (CRUD) operations through HTTP requests. Postman is used to test the API.

## 2. Project Structure
- `Student.java`: Model class containing ID, name, email, department and semester.
- `StudentService.java`: Implements CRUD operations and stores students in an in-memory map.
- `StudentController.java`: Exposes REST endpoints and handles HTTP requests.
- `StudentManagementApplication.java`: Starts the Spring Boot application.

## 3. API Endpoint Description
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## 4. Postman Testing
Insert your own screenshots after running and testing the application.

### 4.1 Add Student (POST) — Expected: 201 Created
![Add Student](screenshots/01-add-student.png)

### 4.2 View All Students (GET) — Expected: 200 OK
![View All](screenshots/02-view-all-students.png)

### 4.3 View Student by ID (GET) — Expected: 200 OK
![View by ID](screenshots/03-view-student-by-id.png)

### 4.4 Update Student (PUT) — Expected: 200 OK
![Update](screenshots/04-update-student.png)

### 4.5 Delete Student (DELETE) — Expected: 204 No Content
![Delete](screenshots/05-delete-student.png)

## 5. Conclusion
The project demonstrates Spring Boot REST controller development, HTTP methods, request and response handling, validation and CRUD operations. Postman provides a practical way to verify each endpoint.

**Before submission:** Replace all placeholders and add your real Postman screenshots.
