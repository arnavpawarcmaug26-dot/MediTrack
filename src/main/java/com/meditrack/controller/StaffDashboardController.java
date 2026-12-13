package com.meditrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.meditrack.service.StaffDashboardService;

@Controller
@RequestMapping("/staff")
public class StaffDashboardController {

	@Autowired
	private StaffDashboardService staffDashboardService;

	public StaffDashboardController() {
		System.out.println("in ctor of " + getClass());
	}

	@GetMapping("/dashboard")
	public String showStaffDashboard(Model map) {
		System.out.println("in show staff dashboard");
		map.addAttribute("dashboard", staffDashboardService.getDashboardDetails());
		return "staff/dashboard";
	}
}