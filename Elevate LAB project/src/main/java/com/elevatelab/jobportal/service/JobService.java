package com.elevatelab.jobportal.service;

import com.elevatelab.jobportal.dto.JobForm;
import com.elevatelab.jobportal.model.Job;
import com.elevatelab.jobportal.model.User;
import com.elevatelab.jobportal.repository.JobRepository;
import com.elevatelab.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public Job createJob(Long employerId, JobForm form) {
        User employer = userRepository.findById(employerId).orElseThrow();
        Job job = Job.builder()
                .title(form.getTitle())
                .description(form.getDescription())
                .location(form.getLocation())
                .employmentType(form.getEmploymentType())
                .employer(employer)
                .build();
        return jobRepository.save(job);
    }

    public List<Job> employerJobs(Long employerId) {
        return jobRepository.findByEmployerIdOrderByCreatedAtDesc(employerId);
    }

    public List<Job> search(String keyword, String location, String type) {
        return jobRepository.search(emptyToNull(keyword), emptyToNull(location), emptyToNull(type));
    }

    public Job get(Long id) {
        return jobRepository.findById(id).orElseThrow();
    }

    private String emptyToNull(String s) {
        return (s == null || s.isBlank()) ? null : s;
    }
}
