package com.elevatelab.jobportal.repository;

import com.elevatelab.jobportal.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByApplicantIdOrderByAppliedAtDesc(Long applicantId);
    List<JobApplication> findByJobIdOrderByAppliedAtDesc(Long jobId);
    boolean existsByApplicantIdAndJobId(Long applicantId, Long jobId);
}
