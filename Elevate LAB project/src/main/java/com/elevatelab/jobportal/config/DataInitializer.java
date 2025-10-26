package com.elevatelab.jobportal.config;

import com.elevatelab.jobportal.model.Job;
import com.elevatelab.jobportal.model.Role;
import com.elevatelab.jobportal.model.User;
import com.elevatelab.jobportal.repository.JobRepository;
import com.elevatelab.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData() {
        return args -> {
            // Employer
            User employer = userRepository.findByEmail("employer@example.com").orElseGet(() ->
                    userRepository.save(User.builder()
                            .name("Employer One")
                            .email("employer@example.com")
                            .password(passwordEncoder.encode("password"))
                            .role(Role.EMPLOYER)
                            .build())
            );

            // Applicant
            userRepository.findByEmail("applicant@example.com").orElseGet(() ->
                    userRepository.save(User.builder()
                            .name("Applicant One")
                            .email("applicant@example.com")
                            .password(passwordEncoder.encode("password"))
                            .role(Role.APPLICANT)
                            .build())
            );

            if (jobRepository.count() == 0) {
                jobRepository.save(Job.builder()
                        .title("Java Backend Developer")
                        .description("Build REST APIs with Spring Boot. Work with MySQL and deploy on cloud.")
                        .location("Remote")
                        .employmentType("Full-time")
                        .employer(employer)
                        .build());
                jobRepository.save(Job.builder()
                        .title("Frontend Engineer")
                        .description("Build responsive UIs with React and Tailwind CSS.")
                        .location("Bangalore")
                        .employmentType("Contract")
                        .employer(employer)
                        .build());
            }
        };
    }
}
