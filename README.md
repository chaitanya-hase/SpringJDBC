# Spring JDBC Student Management System

A simple **Spring Boot + Spring JDBC** project that demonstrates CRUD operations using `JdbcTemplate` with an **H2 in-memory database**.

---

## Features

- Add a Student
- View All Students
- Uses Spring JDBC (`JdbcTemplate`)
- H2 In-Memory Database
- SQL initialization using `schema.sql` and `data.sql`
- Maven Project

---

##  Technologies Used

- Java 17
- Spring Boot
- Spring JDBC
- H2 Database
- Maven
- Eclipse IDE

---

##  Project Structure

```
SpringJDBC
│── src
│   ├── main
│   │   ├── java
│   │   │   └── com.SpringJDBC.SpringJDBC
│   │   │       ├── model
│   │   │       │   └── Student.java
│   │   │       ├── repo
│   │   │       │   └── StudRepo.java
│   │   │       └── SpringJdbcApplication.java
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │       ├── schema.sql
│   │       └── data.sql
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

##  Dependencies

- Spring Boot Starter JDBC
- H2 Database
- Spring Boot Starter Test

---

##  Database Schema

### schema.sql

```sql
CREATE TABLE student (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    tech VARCHAR(100)
);
```

---

##  Sample Data

### data.sql

```sql
INSERT INTO student(id, name, tech)
VALUES (101, 'Hase', 'Blockchain');

INSERT INTO student(id, name, tech)
VALUES (102, 'ABC', 'AI');

INSERT INTO student(id, name, tech)
VALUES (103, 'PQR', 'IoT');
```

---

##  How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/SpringJDBC.git
```

### 2. Open the Project

Import the project into **Eclipse** or **IntelliJ IDEA**.

### 3. Update Maven

```
Right Click Project
    → Maven
        → Update Project
```

### 4. Run the Application

Run

```
SpringJdbcApplication.java
```

The application will automatically:

- Create the database table
- Insert sample records
- Execute CRUD operations

---

##  Example Code

### Save Student

```java
Student student = new Student();

student.setId(104);
student.setName("Chaitanya");
student.setTech("Java");

repo.save(student);
```

### Fetch All Students

```java
System.out.println(repo.findAll());
```

---

##  Concepts Covered

- Spring Boot
- Dependency Injection
- Spring Beans
- JdbcTemplate
- CRUD Operations
- SQL Script Initialization
- Repository Pattern
- H2 Database
- Maven

---

##  Future Improvements

- REST API using Spring Web
- MySQL Integration
- PostgreSQL Support
- Exception Handling
- Validation
- Swagger Documentation
- Unit Testing
- Spring Data JPA
- Docker Support

---

## License

This project is developed for learning and educational purposes.
