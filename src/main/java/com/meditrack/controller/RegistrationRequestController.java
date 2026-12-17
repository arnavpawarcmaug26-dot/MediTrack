package com.meditrack.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.meditrack.entities.AccountStatus;
import com.meditrack.entities.User;
import com.meditrack.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/registration-requests")
public class RegistrationRequestController {

    private final UserService userService;

    // Display all registration requests
    @GetMapping
    public String showRegistrationRequests(Model model) {

        List<User> pendingRequests =
                userService.getStaffRequests(
                        AccountStatus.PENDING);

        List<User> approvedRequests =
                userService.getStaffRequests(
                        AccountStatus.APPROVED);

        List<User> rejectedRequests =
                userService.getStaffRequests(
                        AccountStatus.REJECTED);

        // Send account lists to Thymeleaf
        model.addAttribute(
                "pendingRequests", pendingRequests);

        model.addAttribute(
                "approvedRequests", approvedRequests);

        model.addAttribute(
                "rejectedRequests", rejectedRequests);

        // Send dashboard counts to Thymeleaf
        model.addAttribute(
                "pendingCount", pendingRequests.size());

        model.addAttribute(
                "approvedCount", approvedRequests.size());

        model.addAttribute(
                "rejectedCount", rejectedRequests.size());

        return "admin/registration-requests";
    }

    // Approve a pending request
    @PostMapping("/{id}/approve")
    public String approveRegistration(
            @PathVariable("id") Long id) {

        try {

            userService.approveUser(id);

            return "redirect:/admin/registration-requests?approved";

        } catch (IllegalArgumentException ex) {

            return "redirect:/admin/registration-requests?error";
        }
    }

    // Reject a pending request
    @PostMapping("/{id}/reject")
    public String rejectRegistration(
            @PathVariable("id") Long id) {

        try {

            userService.rejectUser(id);

            return "redirect:/admin/registration-requests?rejected";

        } catch (IllegalArgumentException ex) {

            return "redirect:/admin/registration-requests?error";
        }
    }
}