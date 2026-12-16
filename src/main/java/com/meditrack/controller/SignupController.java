package com.meditrack.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.validation.Valid;

import com.meditrack.dto.SignupRequest;
import com.meditrack.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class SignupController {

    private final UserService userService;

    @GetMapping("/signup")
    public String showSignupForm(Model model) {

        model.addAttribute(
                "signupRequest", new SignupRequest());

        return "signup";
    }

    @PostMapping("/signup")
    public String registerUser(
            @Valid @ModelAttribute("signupRequest") SignupRequest request,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {

            model.addAttribute(
                    "errorMessage",
                    "Please correct the entered details.");

            return "signup";
        }

        try {

            userService.registerUser(request);

            return "redirect:/login?registered=true";

        } catch (IllegalArgumentException ex) {

            model.addAttribute(
                    "errorMessage", ex.getMessage());

            return "signup";

        } catch (DataIntegrityViolationException ex) {

            model.addAttribute(
                    "errorMessage",
                    "Unable to create account. Check that your details "
                    + "are valid and not already registered.");

            return "signup";
        }
    }
}