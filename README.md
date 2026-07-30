# Student Management System

A web-based Student Management System built using Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, and MySQL. The application allows students and administrators to manage student-related information through an easy-to-use web interface.

## Features

- Student registration
- Student login
- Student dashboard
- CRUD operations for student records
- Database integration with MySQL
- Responsive web pages using Thymeleaf

## Tech Stack

- Java 21
- Spring Boot 4.0.7
- Spring MVC
- Spring Data JPA (Hibernate)
- Thymeleaf
- MySQL 8
- Maven
- Apache Tomcat (Embedded)

## Project Structure

```
StudentManagementSystem
│── src/main/java
│── src/main/resources
│   ├── templates
│   ├── static
│   └── application.properties
│── pom.xml
│── mvnw
│── README.md
```

## Prerequisites

- Java 21 
- Maven
- MySQL Server
- Eclipse IDE (or IntelliJ IDEA)

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE student_management;
```

Configure your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Running the Project

Clone the repository:

```bash
git clone https://github.com/your-username/StudentManagementSystem.git
```

Navigate to the project directory:

```bash
cd StudentManagementSystem
```

Run the application:

```bash
mvn spring-boot:run
```

Or run the `StudentManagementSystemApplication.java` class directly from Eclipse.

## Access the Application

After the application starts successfully, open:

```
http://localhost:8084/
```

## Logs

The application starts successfully with:

- Spring Boot 4.0.7
- Java 21
- Embedded Tomcat on Port **8084**
- MySQL Database (`student_management`)

## Future Enhancements

- Home
- Admin Dashboard
- Student Dashboard
-Student Registration via Admin
- View grid 
-Delete and Edit info about each Student
-Payment Status(Pending/Paid)
-Student can download the details via pdf or xl format
--pagination

## Author

**Prashant S. Madival**

## License

This project is intended for learning and educational purposes.
