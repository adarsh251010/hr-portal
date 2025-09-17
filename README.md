# HR Portal 🏢

An **Employee Management System** built with **Spring Boot (Java 17)** and **H2 Database**, featuring REST APIs, Swagger UI documentation, and layered architecture.  

This project demonstrates enterprise-grade backend development practices and can be extended to PostgreSQL/MySQL for production.

---

## 🚀 Features
- Employee CRUD operations (Create, Read, Update, Delete)  
- RESTful API design with Spring Boot  
- In-memory H2 database for quick setup  
- Swagger UI for interactive API docs  
- Layered architecture: Controller → Service → Repository  
- Ready for extension with JWT authentication & role-based access control  

---

## 🛠️ Tech Stack
- **Backend:** Spring Boot 3 (Java 17)  
- **Database:** H2 (in-memory)  
- **Build Tool:** Maven  
- **API Docs:** Springdoc OpenAPI (Swagger)  
- **Testing:** JUnit + Mockito (to be extended)  

---

## 📂 Project Structure

hr-portal-backend/
├── src/main/java/com/adarsh/hr
│ ├── HrPortalApplication.java # Main class
│ ├── employee/
│ │ ├── Employee.java # Entity
│ │ ├── EmployeeRepository.java # Repository
│ │ ├── EmployeeService.java # Service
│ │ └── EmployeeController.java # REST Controller
└── src/main/resources/
└── application.properties # Config

---

## ▶️ Getting Started

### Prerequisites
- Java 17+
- Maven 3.9+

### Run locally
```bash
# Clone the repo
git clone https://github.com/adarsh251010/HR-PORTAL.git
cd HR-PORTAL

# Run the application
mvn spring-boot:run

The app will start at:
👉 http://localhost:8080

Swagger UI:
👉 http://localhost:8080/swagger-ui/index.html

H2 Console:
👉 http://localhost:8080/h2-console (username: sa, password: blank)

📌 API Endpoints

| Method | Endpoint              | Description         |
| ------ | --------------------- | ------------------- |
| GET    | `/api/employees`      | Fetch all employees |
| POST   | `/api/employees`      | Add a new employee  |
| GET    | `/api/employees/{id}` | Get employee by ID  |
| PUT    | `/api/employees/{id}` | Update employee     |
| DELETE | `/api/employees/{id}` | Delete employee     |


