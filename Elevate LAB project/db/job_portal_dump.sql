-- MySQL dump for Job Portal (schema + seed)
-- Adjust database name/charset as needed.

CREATE DATABASE IF NOT EXISTS `job_portal` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `job_portal`;

-- Tables
CREATE TABLE IF NOT EXISTS `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(20) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_users_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `jobs` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(255) NOT NULL,
  `description` longtext NOT NULL,
  `location` varchar(255) NOT NULL,
  `employment_type` varchar(255) NOT NULL,
  `employer_id` bigint NOT NULL,
  `created_at` datetime(6) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_jobs_employer` (`employer_id`),
  CONSTRAINT `fk_jobs_employer` FOREIGN KEY (`employer_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `job_applications` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `applicant_id` bigint NOT NULL,
  `job_id` bigint NOT NULL,
  `status` varchar(20) NOT NULL,
  `cover_letter` longtext,
  `applied_at` datetime(6) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_application_applicant_job` (`applicant_id`, `job_id`),
  KEY `idx_app_job` (`job_id`),
  CONSTRAINT `fk_applicant` FOREIGN KEY (`applicant_id`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_job` FOREIGN KEY (`job_id`) REFERENCES `jobs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Seed users
INSERT INTO `users` (name, email, password, role, created_at)
VALUES
('Employer One','employer@example.com','$2a$10$wK7Kc7A/PLACEHOLDERHASH','EMPLOYER', NOW()),
('Applicant One','applicant@example.com','$2a$10$wK7Kc7A/PLACEHOLDERHASH','APPLICANT', NOW());

-- Seed jobs (employer id assumed 1)
INSERT INTO `jobs` (title, description, location, employment_type, employer_id, created_at)
VALUES
('Java Backend Developer','Build REST APIs with Spring Boot. Work with MySQL and deploy on cloud.','Remote','Full-time',1,NOW()),
('Frontend Engineer','Build responsive UIs with React and Tailwind CSS.','Bangalore','Contract',1,NOW());

-- Note: Replace PLACEHOLDERHASH with a bcrypt hash, or run the app once to let the DataInitializer seed data.
