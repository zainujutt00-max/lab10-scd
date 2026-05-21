# Student Management System - Database Setup

Please run the following SQL script in your MySQL environment (e.g., phpMyAdmin or MySQL Workbench) before running the application.

```sql
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    email VARCHAR(100)
);
```

## How to Run the Application
1. Ensure MySQL is running and the table is created.
2. Build the project using Maven:
   ```bash
   mvn clean package
   ```
3. Run the generated JAR:
   ```bash
   java -jar target/mavenproject1-1.0-SNAPSHOT.jar
   ```
