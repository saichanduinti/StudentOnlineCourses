Student Course Management Application

Project Overview

The Student Course Management System is a web-based application designed to allow students to browse, enroll in courses, and track their learning. It also provides basic functionality for instructors and administrators to manage courses and monitor activities. The system uses Java Spring Boot for the backend, Thymeleaf for the frontend, and MySQL as the database.

Modules Implemented
1. User Authentication

Features Implemented:

Registration: Students can create an account with name, email, and password. Passwords are stored securely (hashed).

Login: Students can log in using their credentials.

Status: Fully functional with DB integration.

2. Course Browsing

Features Implemented:

Students can view all available courses.

Courses are fetched from the MySQL database.

Course details displayed: Course Name, Description, Status.

Only courses with status = APPROVED are visible to students (Admin can approve/reject courses).

Status: Functional with Thymeleaf UI.

3. Enroll Courses

Features Implemented:

Students can enroll in courses directly from the course list page.

Enrollment details stored in the database (linking student and course).

Optional: Simulated payment with transaction ID stored.

Status: Partially functional; basic enrollment works.

Technologies Used

Backend: Java 17, Spring Boot

Frontend: Thymeleaf, HTML, Bootstrap

Database: MySQL

ORM: Spring Data JPA

Logging & Error Handling: Basic SLF4J/Logback implemented