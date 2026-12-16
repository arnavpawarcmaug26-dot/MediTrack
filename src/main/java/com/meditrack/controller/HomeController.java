package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.security.core.Authentication;


import org.springframework.ui.Model;

@Controller
public class HomeController {
	
//    @GetMapping("/")
//    public String home() {
//        return "redirect:/login";
//    }
	
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message",
                "Manage your medical inventory with ease.");

        return "home";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {

        if (authentication.getAuthorities().stream()
                .anyMatch(authority ->
                    authority.getAuthority().equals("ROLE_ADMIN"))) {

            return "redirect:/admin/dashboard";
        }

        return "redirect:/staff/dashboard";
    }
    

}
