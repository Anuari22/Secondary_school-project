# Secondary School API

A Spring Boot REST API for managing secondary school administration and academic records, built with layered architecture (controllers, services, repositories, specifications), security/JWT support, and OpenAPI / Swagger UI documentation.

## What It Can Do & Displays

* **Authentication & Access Control (`AuthController`, `SecurityConfig`, `JwtUtil`)**
    * Handles user authentication / token issuance and enforces endpoint security rules.
    * Configures public access for permitted API routes and Swagger / OpenAPI endpoints while protecting restricted operations.
* **Student Management (`StudentController`, `StudentService`, `StudentRepository`, `StudentSpecification`)**
    * Creates, retrieves, updates, and deletes student records.
    * Supports dynamic filtering and searching of students via Spring Data JPA specifications.
* **Teacher Management (`TeacherController`, `TeacherService`, `TeacherRepository`)**
    * Manages teacher profiles and faculty records across the school.
* **Course Management (`CourseController`, `CourseService`, `CourseRepository`)**
    * Manages secondary school courses and subject offerings.
* **Enrollment Management (`EnrollmentController`, `EnrollmentService`, `EnrollmentRepository`)**
    * Links students to courses and tracks course enrollments.
* **Interactive API Documentation (`OpenApiConfig` / Swagger UI)**
    * Exposes OpenAPI specification and an interactive Swagger UI interface so you can inspect schemas and test endpoints directly in the browser.

## Project Structure

* `src/main/java/com/school/api/controller` — REST API endpoints (`AuthController`, `StudentController`, `TeacherController`, `CourseController`, `EnrollmentController`)
* `src/main/java/com/school/api/service` — Business logic layer (`StudentService`, `TeacherService`, `CourseService`, `EnrollmentService`)
* `src/main/java/com/school/api/repository` — Data access interfaces (`StudentRepository`, `TeacherRepository`, `CourseRepository`, `EnrollmentRepository`)
* `src/main/java/com/school/api/specification` — Dynamic query criteria (`StudentSpecification`)
* `src/main/java/com/school/api/model` — Domain entities (`Student`, `Teacher`, `Course`, `Enrollment`)
* `src/main/java/com/school/api/security` — Security configuration, JWT utilities, and OpenAPI setup (`SecurityConfig`, `JwtUtil`, `OpenApiConfig`)
* `src/main/resources/application.properties` — Application and database configuration

## Getting Started

1. Configure your database connection, JPA settings, and JWT/application properties in `src/main/resources/application.properties`.
2. Start the Spring Boot application from IntelliJ (`SecondarySchoolApiApplication`) or via Maven:
   ```powershell
   .\mvnw.cmd spring-boot:run
