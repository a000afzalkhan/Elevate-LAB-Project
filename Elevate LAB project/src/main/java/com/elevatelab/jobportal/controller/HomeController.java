package com.elevatelab.jobportal.controller;

import com.elevatelab.jobportal.dto.ApplicationForm;
import com.elevatelab.jobportal.model.Job;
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
@RequiredArgsConstructor
public class HomeController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final UserRepository userRepository;

    @GetMapping("/")
    public String home(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false, name = "type") String type,
                       Model model) {
        model.addAttribute("jobs", jobService.search(keyword, location, type));
        model.addAttribute("keyword", keyword);
        model.addAttribute("location", location);
        model.addAttribute("type", type);
        return "index";
    }

    @GetMapping("/jobs/{id}")
    public String jobDetail(@PathVariable Long id, Model model) {
        Job job = jobService.get(id);
        model.addAttribute("job", job);
        model.addAttribute("application", new ApplicationForm());
        return "job_detail";
    }

    @PostMapping("/jobs/{id}/apply")
    @PreAuthorize("hasRole('APPLICANT')")
    public String apply(@PathVariable Long id,
                        @AuthenticationPrincipal User principal,
                        @Valid @ModelAttribute("application") ApplicationForm form,
                        BindingResult result,
                        RedirectAttributes ra) {
        com.elevatelab.jobportal.model.User user =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        try {
            applicationService.apply(user, id, form.getCoverLetter());
        } catch (IllegalStateException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
            return "redirect:/jobs/" + id;
        }
        ra.addFlashAttribute("msg", "Applied successfully");
        return "redirect:/applications";
    }
}
