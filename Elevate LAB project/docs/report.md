# Job Portal System – Project Report

Stack: Java 17, Spring Boot 3, Thymeleaf, Spring Data JPA, Spring Security, MySQL, Maven

## Introduction
Hiring workflows often require a simple yet robust interface for publishing job openings and processing applications.
The goal of this project is to provide an end-to-end solution: user registration and login with distinct roles
(Employer, Applicant), CRUD for jobs, candidate applications with status updates, and practical search/filter
functionality to quickly find relevant positions. The app follows a layered architecture to improve maintainability
and extensibility.

## Abstract
This project implements a role-based Job Portal web application where employers can create and manage job listings
while applicants can browse, search, apply, and track application statuses. The system is built with Spring Boot and
integrates authentication/authorization, server-side rendered views (Thymeleaf), and a relational schema on MySQL.
The deliverables include a runnable web app, seeded test users, and a MySQL dump for schema and sample data.

## Tools Used
- Java 17 – modern language features and long-term support
- Spring Boot 3.3 – application framework and auto-configuration
- Spring Web – MVC controllers and routing
- Thymeleaf – server-side HTML templating
- Spring Data JPA – ORM for database access
- Spring Security – authentication and role-based authorization
- Validation – DTO/input validation
- Lombok – reduce boilerplate
- MySQL – relational datastore
- Maven – build and dependency management

## Steps Involved in Building the Project
1. Project scaffolding – Spring Boot Maven project with required starters in `pom.xml`; added Lombok and DevTools.
2. Database configuration – MySQL via `src/main/resources/application.properties` with env var overrides
   (`JDBC_URL`, `DB_USERNAME`, `DB_PASSWORD`) and `spring.jpa.hibernate.ddl-auto=update` during dev.
3. Domain modeling – Entities `User`, `Job`, `JobApplication` with enums `Role` and `JobApplicationStatus`.
   Mapped relations and `@PrePersist` timestamps.
4. Data access layer – Repositories (`UserRepository`, `JobRepository`, `JobApplicationRepository`) with JPQL search
   supporting keyword, location, and type.
5. Business logic – Services for registration (`UserService`), jobs (`JobService`), and applications (`ApplicationService`),
   preventing duplicate applications and restricting status updates to the employer.
6. Security – `SecurityConfig` for custom login, role routes (`/employer/**`, `/applications`), CSRF forms, BCrypt passwords,
   and `UserDetailsService` backed by the `users` table.
7. Web layer & UI – Controllers (`AuthController`, `HomeController`, `EmployerController`, `ApplicationController`) and
   Thymeleaf templates for browse/search, details, posting, applying, and reviewing applications; shared header fragment
   and basic CSS.
8. Seeding & DB dump – `DataInitializer` to seed employer/applicant users and sample jobs; `db/job_portal_dump.sql` with
   schema and sample inserts.
9. Verification – Validate flows: register/login, post jobs, search/browse, apply, and update statuses.

## Conclusion
The Job Portal meets the objectives with a clean architecture, secure authentication, and practical features for
employers and applicants. Spring Boot, Thymeleaf, JPA, and MySQL offer a balanced, reliable stack. The project is
ready for enhancements like resume uploads, analytics, and email notifications.
