# Job Portal (Spring Boot)

Employers can post jobs, applicants can browse and apply.

## Tech
- Spring Boot 3 (Web, Thymeleaf, Security, Data JPA, Validation)
- MySQL
- Maven

## Run locally
1. Ensure MySQL is running and you have a user with access.
2. Set env vars or edit `src/main/resources/application.properties`:
   - `JDBC_URL` (default: `jdbc:mysql://localhost:3306/job_portal?createDatabaseIfNotExist=true...`)
   - `DB_USERNAME` (default: `root`)
   - `DB_PASSWORD` (default: empty)
3. Build and run:
```bash
mvn spring-boot:run
```

## Test credentials
- Employer: `employer@example.com` / `password`
- Applicant: `applicant@example.com` / `password`

Seeded via `DataInitializer` at startup if not present.

## Features
- Registration/Login with roles (Employer, Applicant)
- Employers: post jobs and view own listings
- Applicants: browse/search, view details, apply, and track application status

## DB dump
A MySQL dump is available at `db/job_portal_dump.sql` (schema + sample data). You can import it with:
```bash
mysql -u <user> -p < db/job_portal_dump.sql
```

## Notes
- CSRF is enabled by default for forms.
- You can configure MySQL creds via env vars without changing code.
- To change server port, set `server.port` in `application.properties`.
