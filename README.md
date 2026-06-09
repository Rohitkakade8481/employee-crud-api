# Employee Management System - Spring Boot CRUD API

## Project Overview

This project is a RESTful CRUD API developed using Spring Boot, Spring Data JPA, and MySQL.
The application performs Create, Read, Update, and Delete operations for Employee Management.

The project follows clean coding practices and uses:

* Constructor Injection
* ResponseEntity
* Layered Architecture
* REST API Standards

---

# Technologies Used

* Java 17
* Spring Boot 3
* Maven
* Spring Data JPA
* Hibernate
* MySQL
* Lombok
* Postman
* Git & GitHub

---

# Features

* Create Employee
* Get All Employees
* Get Employee By ID
* Update Employee
* Delete Employee
* MySQL Database Integration
* RESTful APIs
* Proper HTTP Status Codes
* Constructor Injection


---

# Project Structure

```text
employee-crud-api
│
├── src/main/java/com/example/demo
│   ├── controller
│   │     EmployeeController.java
│   │
│   ├── entity
│   │     Employee.java
│   │
│   ├── repository
│   │     EmployeeRepository.java
│   │
│   ├── service
│   │     EmployeeService.java
│   │
│   └── DemoApplication.java
│
├── src/main/resources
│   └── application.properties
│
├── pom.xml
└── README.md
```

---

# Database Design

## Database Name

```sql
employee_db
```


## Table Structure

| Column Name | Data Type |
| ----------- | --------- |
| id          | BIGINT    |
| name        | VARCHAR   |
| email       | VARCHAR   |
| department  | VARCHAR   |
| salary      | DOUBLE    |

---

# MySQL Database Setup

## Step 1: Open MySQL

Run the following query:

```sql
CREATE DATABASE employee_db;
```

---

# Maven Dependencies

Add the following dependencies in `pom.xml`

```xml
<dependencies>

    <!-- Spring Boot Starter Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- Spring Boot Starter Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>

    <!-- MySQL Driver -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>

</dependencies>
```

---

# Application Properties Configuration

Create `application.properties` file inside:

```text
src/main/resources
```

Add the following configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

---

# API Endpoints

## Base URL

```text
http://localhost:8080/api/employees
```

---

## 1. Create Employee

### Endpoint

```http
POST /api/employees
```

### Request Body

```json
{
  "name": "Rohit",
  "email": "rohit@gmail.com",
  "department": "IT",
  "salary": 50000
}
```

### Response

```json
{
  "id": 1,
  "name": "Rohit",
  "email": "rohit@gmail.com",
  "department": "IT",
  "salary": 50000
}
```

### Status Code

```text
201 CREATED
```

---

## 2. Get All Employees

### Endpoint

```http
GET /api/employees
```

### Response

```json
[
  {
    "id": 1,
    "name": "Rohit",
    "email": "rohit@gmail.com",
    "department": "IT",
    "salary": 50000
  }
]
```

### Status Code

```text
200 OK
```

---

## 3. Get Employee By ID

### Endpoint

```http
GET /api/employees/1
```

### Status Code

```text
200 OK
```

---

## 4. Update Employee

### Endpoint

```http
PUT /api/employees/1
```

### Request Body

```json
{
  "name": "Rohit Updated",
  "email": "rohitupdated@gmail.com",
  "department": "Development",
  "salary": 70000
}
```

### Status Code

```text
200 OK
```

---

## 5. Delete Employee

### Endpoint

```http
DELETE /api/employees/1
```

### Response

```text
Employee deleted successfully
```

### Status Code

```text
200 OK
```

---

# Running the Application

## Step 1: Clone Repository

```bash
git clone <your-github-repository-link>
```

---

## Step 2: Open Project

Open project in:

* IntelliJ IDEA
* Spring Tool Suite (STS)
* VS Code

---

## Step 3: Configure Database

Update database username and password in:

```text
application.properties
```

---

## Step 4: Run Application

Using Maven:

```bash
mvn spring-boot:run
```

OR run:

```text
DemoApplication.java
```

---

# Postman Testing

Use Postman to test all APIs.

## HTTP Methods Used

| Method | Operation |
| ------ | --------- |
| POST   | Create    |
| GET    | Read      |
| PUT    | Update    |
| DELETE | Delete    |

---



# Clean Coding Practices Used

* Constructor Injection
* Layered Architecture
* ResponseEntity
* REST API Standards
* Meaningful Method Names
* Separation of Concerns

---

# Future Enhancements

* Exception Handling
* Validation
* Swagger Documentation
* JWT Authentication
* Spring Security
* Pagination & Sorting
* DTO Pattern
* Global Exception Handler

---

# Author

Rohit Kakade


---
