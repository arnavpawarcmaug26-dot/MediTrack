package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.ui.Model;

@Controller
public class HomeController {
	
//    @GetMapping("/")
//    public String home() {
//        return "redirect:/login";
//    }
	
    @GetMapping("/hello")
    public String hello(Model model) {
        model.addAttribute("message", "Hello World! Welcome to MediTrack.");
        return "hello";
    }
    

}
