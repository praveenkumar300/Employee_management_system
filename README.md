# Employee Management System

A Spring Boot-based **Employee Management System** that supports:

-  Create, Read, Update, and Delete (CRUD) operations for employees  
-  Search, filter, and sort employees by role or state  
-  REST API endpoints built with Spring Boot  
-  MySQL database integration for persistent storage  

---

##  Tech Stack

| Layer            | Technology          |
|------------------|---------------------|
| Backend          | Java 17+, Spring Boot |
| Persistence      | Spring Data JPA, Hibernate |
| Database         | MySQL               |
| Build Tool       | Maven               |
| Tools            | Postman, Git        |

---

##  Getting Started

###  Prerequisites

- Java 17 or above
- MySQL Server
- Maven
- Git

---

### 📥 Clone the Repository

```bash
git clone https://github.com/praveenkumar300/Employee_management_system.git
cd Employee_management_system

1. Open MySQL and create a database:
 CREATE DATABASE employee_db;
2. Open src/main/resources/application.properties and configure your DB credentials:
 spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
 spring.datasource.username=your_mysql_username
 spring.datasource.password=your_mysql_password
 spring.jpa.hibernate.ddl-auto=update
3.  Run the Application
 mvn spring-boot:run


 
