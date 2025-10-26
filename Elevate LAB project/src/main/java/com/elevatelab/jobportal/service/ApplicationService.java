package com.elevatelab.jobportal.service;

import com.elevatelab.jobportal.model.Job;
import com.elevatelab.jobportal.model.JobApplication;
import com.elevatelab.jobportal.model.JobApplicationStatus;
import com.elevatelab.jobportal.model.User;
import com.elevatelab.jobportal.repository.JobApplicationRepository;
import com.elevatelab.jobportal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import org.springframework.security.access.AccessDeniedException;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    @Transactional
    public JobApplication apply(User applicant, Long jobId, String coverLetter) {
        Job job = jobRepository.findById(jobId).orElseThrow();
        if (applicationRepository.existsByApplicantIdAndJobId(applicant.getId(), jobId)) {
            throw new IllegalStateException("You have already applied to this job.");
        }
        JobApplication app = JobApplication.builder()
                .applicant(applicant)
                .job(job)
                .status(JobApplicationStatus.APPLIED)
                .coverLetter(coverLetter)
                .build();
        return applicationRepository.save(app);
    }

    public List<JobApplication> myApplications(Long applicantId) {
        return applicationRepository.findByApplicantIdOrderByAppliedAtDesc(applicantId);
    }

    public List<JobApplication> applicationsForJob(Long jobId) {
        return applicationRepository.findByJobIdOrderByAppliedAtDesc(jobId);
    }

    @Transactional
    public JobApplication updateStatus(Long employerId, Long applicationId, JobApplicationStatus status) {
        JobApplication app = applicationRepository.findById(applicationId).orElseThrow();
        Long ownerId = app.getJob().getEmployer().getId();
        if (!ownerId.equals(employerId)) {
            throw new AccessDeniedException("Not allowed to modify this application");
        }
        app.setStatus(status);
        return applicationRepository.save(app);
    }
}
