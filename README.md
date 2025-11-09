# Spring Security Assignment

Project Overview

This project demonstrates:
- **JWT Authentication**
- **Role-Based Authorization**
- **Password Encryption (BCrypt)**
- **Stateless Session Management**
- **H2 In-Memory Database**
- **Swagger UI for API Testing**

It allows users to **register, log in, and manage employees** securely using JSON Web Tokens.

Features
•	JWT-based user authentication  
•	Role-based access control (Admin/User)  
•	Password encryption using BCrypt  
•	RESTful API endpoints for employee management  
•	Swagger UI for API testing  
•	H2 Database integration (in-memory, no setup required)  
•	Stateless backend (no sessions, uses JWT for each request)

Tech Stack
-	**Java 17+**
-	**Spring Boot 3+**
-	**Spring Security 6**
-	**Spring Data JPA**
-	**H2 Database**
-	**JWT (JSON Web Token)**
-	**Swagger / OpenAPI**

Package Structure

com.example.employeemgmt
├── config
│ └── SecurityConfig.java
│ └── DataLoader.java
│ └── DataInitialiser.java
│ └── OpenApiConfig.java
├── controller
│ ├── AuthController.java
│ └── EmployeeController.java
│ └── ProfileController.java
├── dto
│ ├── LoginRequest.java
├── expection
│ ├── GlobalExceptionHandler.java
├── model
│ ├── User.java
│ └── Employee.java
├── repository
│ ├── UserRepository.java
│ └── EmployeeRepository.java
├── security
│ └── AuthEntryPointJwt.java
│ └── CustomAccessDeniedHandler.java
│ ├── JwtAuthFilter.java
│ └── JwtUtil.java
├── EmployeemanagementApplication.java
└-resources
│ └── application.properties

How Authentication Works
1. A user logs in using the `/api/auth/login` endpoint.  
   {
   "username": "admin",
   "password": "1234"
   }
   If the credentials are valid, a JWT token is returned:
   {
   "token": "eyJhbGciOiJIUzI1NiJ9..."
   }
   Copy this token and use it in the Authorization header in Swagger UI:
   Bearer <paste_token_here>
   Once authorized, the user can access secured endpoints like /api/employees.

Example Users in H2 Database
Username	Password	Role
admin	    1234     	ROLE_ADMIN
user        user123	    ROLE_USER

Important Links
Swagger UI	http://localhost:8080/swagger-ui/index.html
H2 Console	http://localhost:8080/h2-console

H2 Console Configuration:
JDBC URL → jdbc:h2:mem:employeedb
Username → sa
Password → (leave blank)

API Endpoints
Method	   Endpoint	              Description
POST	   /api/auth/login	      Login and get JWT token
POST	   /api/auth/register	  Register a new user (optional)

👩‍💼 Employee Management
Method	       Endpoint	               Description	        Access
GET	           /api/employees	       Get all employees	ADMIN, USER
POST      	   /api/employees	       Add new employee	    ADMIN
PUT	           /api/employees/{id}	   Update employee	    ADMIN
DELETE	       /api/employees/{id}	   Delete employee   	ADMIN

Running the Project
1.Build and Run
mvn spring-boot:run
2. Access in Browser
   Swagger UI → http://localhost:8080/swagger-ui/index.html
   H2 Console → http://localhost:8080/h2-console
3. Test Login
   Use /api/auth/login to get a token:
   {
   "username": "admin",
   "password": "1234"
   }
   Paste token in Swagger’s Authorize box with:
   Bearer <your_token_here>
   Then you can access secured endpoints.

Conclusion
   This project demonstrates a secure and modern approach to building a REST API with Spring Boot and Spring Security.
   It integrates JWT authentication, role-based access, password encryption, and Swagger for API documentation and testing.
   All assignment objectives have been met successfully.

