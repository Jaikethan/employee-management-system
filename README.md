# Employee Management System (EMS)

[![Java](https://img.shields.io/badge/Java-17-informational)](#)  
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)](#)  
[![License](https://img.shields.io/badge/License-MIT-blue)](#)

Simple backend REST API built with **Java (Spring Boot)** and **H2** (in-memory SQL).  
Resume-ready project demonstrating Java, Spring Data JPA, REST APIs, and SQL.

---

## Live / Demo
> Local only (H2 in-memory). To run locally follow instructions below.

---

## Tech stack
- Java 17+ (OpenJDK / Temurin)  
- Spring Boot 3.x (Spring Web, Spring Data JPA)  
- H2 (in-memory) — replaceable with MySQL  
- Maven  
- curl / Postman for testing

---

## Features
- Create / Read / Update / Delete employees (CRUD)  
- Search by name or department (case-insensitive)  
- Pagination & sorting for list endpoints  
- JPA persistence with simple schema  
- Sample curl commands and Postman examples included

---

## Database schema (employees)
```sql
CREATE TABLE employees (
  id INT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(100),
  last_name VARCHAR(100),
  email VARCHAR(150) UNIQUE,
  department VARCHAR(100),
  job_title VARCHAR(100),
  salary DECIMAL(12,2),
  date_of_joining DATE
);
