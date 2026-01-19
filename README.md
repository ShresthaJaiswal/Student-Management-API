# Student Management API

Simple REST API to manage students and departments built with Spring Boot, Hibernate, and H2 database.

## How to Run
1. Open project in IDE
2. Run `DemoApplication.java`
3. API runs at `http://localhost:8080`

## Endpoints

### Students
- GET `/students?page=0&size=10` - Get all students (paginated)
- GET `/students/id/{id}?page=0&size=10` - Get student by ID (paginated)
- GET `/students/age/{age}?page=0&size=10` - Get students by age (paginated)
- POST `/students` - Create student (body: name, email, age, course)
- DELETE `/students/id/{id}` - Delete student

### Departments
- GET `/department?page=0&size=10` - Get all departments (paginated)
- GET `/department/id/{id}` - Get department by ID
- POST `/department` - Create department (body: name)
- DELETE `/department/id/{id}` - Delete department