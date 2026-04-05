# 💰 Finance Backend System (Spring Boot)

A Spring Boot-based backend application for managing personal financial records like income and expenses. It provides REST APIs for CRUD operations along with a financial summary feature (income, expense, balance calculation). This project demonstrates backend development using Spring Boot, MySQL, REST APIs, validation, and exception handling.

## 🚀 Project Objective
To build a backend system that helps users track income and expenses efficiently and provides a financial summary with clean architecture, validation, and proper error handling.

## ✨ Features
- Add financial records (Income / Expense)
- View all records
- Get record by ID
- Update records
- Delete records
- Financial summary API (Income, Expense, Balance)
- Input validation
- Exception handling
- MySQL database integration
- REST API architecture

## 🛠️ Tech Stack
Java 17, Spring Boot, Spring Web, Spring Data JPA (Hibernate), MySQL, Maven

## 📂 Project Structure
src/main/java/com/finance/backend  
├── controller → REST APIs  
├── model → Entity class  
├── repository → Database layer  
├── service → Business logic (optional)  
├── dto → Data Transfer Object (optional)  
├── exception → Global exception handling  

## ⚙️ Setup Instructions

Database:
CREATE DATABASE finance_db;

application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db  
spring.datasource.username=root  
spring.datasource.password=YOUR_PASSWORD  
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver  
spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect  
server.port=8081  

Run Project:
Run FinanceBackendApplication.java

## 📌 API Endpoints
POST /api/records → Create record  
GET /api/records → Get all records  
GET /api/records/{id} → Get record by ID  
PUT /api/records/{id} → Update record  
DELETE /api/records/{id} → Delete record  
GET /api/records/summary → Financial summary  

## 🧾 Validation Example
@NotNull  
private Double amount;  

@NotBlank  
private String type;  

@NotBlank  
private String category;  

Invalid Request:

```json
{
  "amount": null,
  "type": "",
  "category": ""
}
```

Validation Error Response:

```json
{
  "error": "Validation failed",
  "message": "Invalid input data"
}
```

## ⚠️ Exception Handling Example
GET /api/records/99

Response:

```json
{
  "error": "Record not found",
  "message": "No record exists with given ID"
}
```

Global Exception Handler:

```json
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public String handleException(RuntimeException ex) {
        return ex.getMessage();
    }
}
```

## 📊 Sample Request
```json
{
  "amount": 5000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-05",
  "notes": "Monthly salary"
}
```

## 📈 Summary Response

```json
{
  "income": 50000,
  "expense": 20000,
  "balance": 30000
}
```

## 🔥 Key Concepts Used
REST API Development  
Spring Boot Architecture  
Validation (@Valid, @NotNull, @NotBlank)  
Exception Handling (@RestControllerAdvice)  
MySQL Integration  
Layered Architecture  

## 📌 Project Status
✔ CRUD APIs Completed  
✔ Validation Added  
✔ Exception Handling Implemented  
✔ Summary API Working  
✔ Database Connected  

## 🚀 Future Improvements
Service Layer Architecture  
DTO Mapping  
Spring Security (Login & Roles)  
React Frontend Integration  
JWT Authentication  

## 👨‍💻 Author
Ankit  
