package com.elevatelab.jobportal.controller;

import com.elevatelab.jobportal.dto.JobForm;
import com.elevatelab.jobportal.model.Job;
import com.elevatelab.jobportal.model.JobApplicationStatus;
import com.elevatelab.jobportal.repository.UserRepository;
import com.elevatelab.jobportal.service.ApplicationService;
import com.elevatelab.jobportal.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employer")
@RequiredArgsConstructor
@PreAuthorize("hasRole('EMPLOYER')")
public class EmployerController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final UserRepository userRepository;

    @GetMapping("/jobs")
    public String jobs(@AuthenticationPrincipal User principal, Model model) {
        com.elevatelab.jobportal.model.User employer =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        model.addAttribute("jobs", jobService.employerJobs(employer.getId()));
        return "employer/jobs";
    }

    @GetMapping("/jobs/new")
    public String newJob(Model model) {
        model.addAttribute("job", new JobForm());
        return "employer/job_form";
    }

    @PostMapping("/jobs")
    public String create(@AuthenticationPrincipal User principal,
                         @Valid @ModelAttribute("job") JobForm form,
                         BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) return "employer/job_form";
        com.elevatelab.jobportal.model.User employer =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        jobService.createJob(employer.getId(), form);
        ra.addFlashAttribute("msg", "Job posted");
        return "redirect:/employer/jobs";
    }

    @GetMapping("/jobs/{jobId}/applications")
    public String jobApplications(@PathVariable Long jobId,
                                  @AuthenticationPrincipal User principal,
                                  Model model,
                                  RedirectAttributes ra) {
        com.elevatelab.jobportal.model.User employer =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        Job job = jobService.get(jobId);
        if (!job.getEmployer().getId().equals(employer.getId())) {
            ra.addFlashAttribute("error", "You are not allowed to view this job's applications.");
            return "redirect:/employer/jobs";
        }
        model.addAttribute("job", job);
        model.addAttribute("applications", applicationService.applicationsForJob(jobId));
        model.addAttribute("statuses", JobApplicationStatus.values());
        return "employer/job_applications";
    }

    @PostMapping("/applications/{appId}/status")
    public String updateStatus(@PathVariable Long appId,
                               @RequestParam("status") String status,
                               @AuthenticationPrincipal User principal,
                               RedirectAttributes ra) {
        com.elevatelab.jobportal.model.User employer =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        try {
            JobApplicationStatus s = JobApplicationStatus.valueOf(status);
            com.elevatelab.jobportal.model.JobApplication updated =
                    applicationService.updateStatus(employer.getId(), appId, s);
            ra.addFlashAttribute("msg", "Status updated to " + s.name());
            return "redirect:/employer/jobs/" + updated.getJob().getId() + "/applications";
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("error", "Invalid status");
            return "redirect:/employer/jobs";
        } catch (org.springframework.security.access.AccessDeniedException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
            return "redirect:/employer/jobs";
        }
    }
}
