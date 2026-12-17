package com.meditrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.meditrack.entities.AccountStatus;
import com.meditrack.service.AdminDashboardService;
import com.meditrack.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired
    private AdminDashboardService adminDashboardService;

    @Autowired
    private UserService userService;

    public AdminDashboardController() {

        System.out.println("in ctor of" + getClass());
    }

    @GetMapping("/dashboard")
    public String showAdminDashboard(Model map) {

        System.out.println("in show admin dashboard");

        // Existing dashboard information
        map.addAttribute(
                "dashboard",
                adminDashboardService.getDashboardDetails()
        );

        // Count pending registration requests
        map.addAttribute(
                "pendingCount",
                userService.countStaffRequests(
                        AccountStatus.PENDING)
        );

        return "admin/dashboard";
    }
}