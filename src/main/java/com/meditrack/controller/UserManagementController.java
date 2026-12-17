package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.meditrack.dto.SignupRequest;
import com.meditrack.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class UserManagementController {

    private final UserService userService;

    // Display all staff members
    @GetMapping
    public String getAllStaff(Model model) {

        model.addAttribute("staffList", userService.getAllStaff());

        return "admin/users";
    }

    // Show add staff form
    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("signupRequest", new SignupRequest());

        return "admin/user-form";
    }

    // Save new staff member
    @PostMapping("/save")
    public String saveStaff(
            @Valid @ModelAttribute("signupRequest") SignupRequest request,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (result.hasErrors()) {
            return "admin/user-form";
        }

        try {
            userService.registerUser(request);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Staff member added successfully!");

            return "redirect:/admin/users";

        } catch (IllegalArgumentException e) {

            model.addAttribute("errorMessage", e.getMessage());

            return "admin/user-form";
        }
    }

    // Delete staff member
    @PostMapping("/{id}/delete")
    public String deleteStaff(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            userService.deleteStaff(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Staff member deleted successfully!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/admin/users";
    }
}