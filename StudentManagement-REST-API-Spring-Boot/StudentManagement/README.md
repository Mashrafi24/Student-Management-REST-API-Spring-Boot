# Student Management REST API Using Spring Boot

A simple REST API for managing student records using Java 17, Spring Boot, Spring Web, Maven and Postman.

## Run in IntelliJ IDEA
1. Extract this ZIP.
2. Open IntelliJ IDEA → File → Open → select the `StudentManagement` folder (the folder containing `pom.xml`).
3. Set Project SDK to Java 17 or later and allow Maven to import dependencies.
4. Open `StudentManagementApplication.java` and click Run.
5. The API runs at `http://localhost:8080`.

Or run `mvn spring-boot:run` from the project folder.

## API endpoints

| Method | URL | Purpose | Success status |
|---|---|---|---|
| POST | `/api/students` | Add student | 201 Created |
| GET | `/api/students` | Get all students | 200 OK |
| GET | `/api/students/{id}` | Get student by ID | 200 OK |
| PUT | `/api/students/{id}` | Update student | 200 OK |
| DELETE | `/api/students/{id}` | Delete student | 204 No Content |

Missing students return 404. Duplicate IDs return 409. Invalid fields return 400.

## Sample JSON
Use this body for POST `http://localhost:8080/api/students`:
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

## Postman test sequence
1. POST `http://localhost:8080/api/students` — use the sample JSON above.
2. GET `http://localhost:8080/api/students` — view all records.
3. GET `http://localhost:8080/api/students/101` — view one record.
4. PUT `http://localhost:8080/api/students/101` — send updated JSON, e.g. name `Rahim Ahmed Updated` and semester `6th`.
5. DELETE `http://localhost:8080/api/students/101` — delete the record.

## Storage note
This assignment permits ArrayList or HashMap storage. This project uses an in-memory ConcurrentHashMap. Records are lost when the application stops. No database configuration is needed.

## Screenshots required
Capture your own Postman screenshots and save them in a `screenshots/` folder:
- `01-add-student.png`
- `02-view-all-students.png`
- `03-view-student-by-id.png`
- `04-update-student.png`
- `05-delete-student.png`

Each screenshot should show the HTTP method, request URL, response and status code. Do not submit fabricated screenshots.
