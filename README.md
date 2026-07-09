# Employee Management System



---

## Features

- CRUD operations for employee management
- RESTful APIs
- Spring Data JPA integration
- Embedded H2 database
- DTO (Data Transfer Object) pattern
- Request validation using Jakarta Validation
- Global exception handling with Controller Advice
- Layered architecture (Controller, Service, Repository)

---

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Jakarta Validation

---

## Architecture

```text
Client
   │
   ▼
Employee Management System (Port 8081)
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository (Spring Data JPA)
   │
   ▼
H2 Database
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create a new employee |
| GET | `/api/employees` | Retrieve all employees |
| GET | `/api/employees/{id}` | Retrieve an employee by ID |
| PUT | `/api/employees/{id}` | Update an existing employee |
| DELETE | `/api/employees/{id}` | Delete an employee |

---

## Screenshots

### Create Employee
<img width="1512" height="968" alt="POST employees" src="https://github.com/user-attachments/assets/06fec753-5f7e-4e39-b807-fa1f87f14583" />


### Get All Employees
<img width="1919" height="978" alt="GETemployees" src="https://github.com/user-attachments/assets/ba291e6f-efad-4d8a-893c-b78fff1b78d2" />


### Get Employee by ID

<img width="1919" height="973" alt="GETemployee ID" src="https://github.com/user-attachments/assets/10e2440a-e3e7-4960-ae86-3d2f6e7b02f9" />


### Update Employee

<img width="1450" height="861" alt="PUT employee" src="https://github.com/user-attachments/assets/633622b4-c43a-4e0a-83b5-656294f3a502" />
<img width="1418" height="839" alt="PUT employee example" src="https://github.com/user-attachments/assets/fff36f1f-bc79-45be-8ccb-67e43568a741" />



### Delete Employee

<img width="1468" height="991" alt="DEL employee" src="https://github.com/user-attachments/assets/75fa2f1d-e552-43b5-8e31-56f33e6f4a24" />
<img width="1593" height="980" alt="DEL employee example" src="https://github.com/user-attachments/assets/d56373cf-ecf7-4e43-942a-bdd1d884cbef" />



