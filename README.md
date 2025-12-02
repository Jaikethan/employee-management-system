# Employee Management System (EMS)

[![Java](https://img.shields.io/badge/Java-17-informational)](#)  [![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)](#)  [![License](https://img.shields.io/badge/License-MIT-blue)](#)

A compact, resume-ready backend REST API built with **Java (Spring Boot)** and **H2** (in-memory SQL). This project demonstrates practical backend skills: REST endpoints, persistence with JPA, pagination, sorting, and testing with curl/Postman.

---

## 🔗 Repository

`https://github.com/Jaikethan/employee-management-system`

---

## Tech stack

* Java 17+ (OpenJDK / Temurin)
* Spring Boot 3.x (Spring Web, Spring Data JPA)
* H2 (in-memory SQL) — easy to replace with MySQL
* Maven
* curl / Postman for testing

---

## Features

* Full CRUD for Employee records (Create, Read, Update, Delete)
* Search by first/last name or department (case-insensitive)
* Pagination & sorting using Spring Data `Pageable`
* JPA-based persistence; H2 console available for debugging
* Simple, clear API design suitable for interviews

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
```

---

## Quick start (local)

1. Install Java 17+ and Maven.
2. Clone the repo:

```bash
git clone https://github.com/Jaikethan/employee-management-system.git
cd employee-management-system
```

3. Build:

```bash
mvn clean package
```

4. Run:

```bash
mvn spring-boot:run
```

5. Server runs at `http://localhost:8080`.

> H2 Console (for debugging): `http://localhost:8080/h2-console`
> JDBC URL: `jdbc:h2:mem:employeedb` — User: `sa` — Password: *(blank)*

---

## API Endpoints (examples)

### Create employee (POST)

```
POST /api/employees
Content-Type: application/json
Body:
{
  "firstName":"Kethan",
  "lastName":"Patel",
  "email":"kethan@example.com",
  "department":"Engineering",
  "jobTitle":"Intern",
  "salary":250000
}
```

### Get by id (GET)

```
GET /api/employees/{id}
```

### Search with pagination (GET)

```
GET /api/employees?q={query}&page=0&size=10&sort=id,asc
```

### Update (PUT)

```
PUT /api/employees/{id}
Content-Type: application/json
Body similar to Create
```

### Delete (DELETE)

```
DELETE /api/employees/{id}
```

---

## Example `curl` commands

Create:

```bash
curl -X POST -H "Content-Type: application/json" \
 -d '{"firstName":"Kethan","lastName":"Patel","email":"kethan@example.com","department":"Engineering","jobTitle":"Intern","salary":250000}' \
 http://localhost:8080/api/employees
```

Get:

```bash
curl http://localhost:8080/api/employees/1
```

Search:

```bash
curl "http://localhost:8080/api/employees?q=Kethan&page=0&size=5&sort=id,asc"
```

Delete:

```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

---

## Switch to MySQL (optional)

1. Add connector to `pom.xml`:

```xml
<dependency>
  <groupId>mysql</groupId>
  <artifactId>mysql-connector-java</artifactId>
  <scope>runtime</scope>
</dependency>
```

2. Update `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db?useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

3. Start MySQL and run the app.

---

## License

MIT
