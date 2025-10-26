package com.elevatelab.jobportal.controller;

import com.elevatelab.jobportal.repository.UserRepository;
import com.elevatelab.jobportal.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
@PreAuthorize("hasRole('APPLICANT')")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final UserRepository userRepository;

    @GetMapping("/applications")
    public String myApplications(@AuthenticationPrincipal User principal, Model model) {
        com.elevatelab.jobportal.model.User applicant =
                userRepository.findByEmail(principal.getUsername()).orElseThrow();
        model.addAttribute("applications", applicationService.myApplications(applicant.getId()));
        return "applications";
    }
}
