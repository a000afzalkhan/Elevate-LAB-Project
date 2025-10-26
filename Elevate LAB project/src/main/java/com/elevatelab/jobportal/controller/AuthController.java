package com.elevatelab.jobportal.controller;

import com.elevatelab.jobportal.dto.RegisterRequest;
import com.elevatelab.jobportal.model.Role;
import com.elevatelab.jobportal.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("register", new RegisterRequest());
        model.addAttribute("roles", Role.values());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("register") RegisterRequest req,
                           BindingResult result,
                           org.springframework.ui.Model model,
                           RedirectAttributes ra) {
        if (userService.emailExists(req.getEmail())) {
            result.rejectValue("email", "", "Email already in use");
        }
        if (result.hasErrors()) {
            model.addAttribute("roles", Role.values());
            return "auth/register";
        }
        userService.register(req);
        ra.addFlashAttribute("msg", "Registration successful. Please login.");
        return "redirect:/login";
    }
}
