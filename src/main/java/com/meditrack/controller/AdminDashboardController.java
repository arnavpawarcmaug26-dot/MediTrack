package com.meditrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.meditrack.service.AdminDashboardService;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {
	@Autowired
	private AdminDashboardService adminDashboardService;
	public AdminDashboardController() {
		System.out.println("in ctor of" + getClass());
	}
	@GetMapping("/dashboard")
	public String showAdminDashboard(Model map) {
		System.out.println("in show admin dashboard");
		map.addAttribute("dashboard", adminDashboardService.getDashboardDetails());
		return "admin/dashboard";
	}

}
