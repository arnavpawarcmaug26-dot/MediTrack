package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.meditrack.service.ExpiryAlertServiceImpl;

@Controller
@RequestMapping("/expiry-alerts")
public class ExpiryAlertController {

    private final ExpiryAlertServiceImpl expiryAlertService;

    public ExpiryAlertController(ExpiryAlertServiceImpl expiryAlertService) {
        this.expiryAlertService = expiryAlertService;
    }

    @GetMapping
    public String showAllAlerts(Model model) {
        addCounts(model);
        model.addAttribute("expiryAlerts",
                expiryAlertService.getAllExpiryAlerts());
        model.addAttribute("pageTitle", "All Expiry Alerts");
        return "expiry/expiry-alerts";
    }

    @GetMapping("/expired")
    public String showExpiredMedicines(Model model) {
        addCounts(model);
        model.addAttribute("expiryAlerts",
                expiryAlertService.getExpiredMedicines());
        model.addAttribute("pageTitle", "Expired Medicines");
        return "expiry/expiry-alerts";
    }

    @GetMapping("/soon")
    public String showExpiringSoonMedicines(Model model) {
        addCounts(model);
        model.addAttribute("expiryAlerts",
                expiryAlertService.getExpiringSoonMedicines());
        model.addAttribute("pageTitle", "Expiring Soon Medicines");
        return "expiry/expiry-alerts";
    }

    private void addCounts(Model model) {
        model.addAttribute("expiredCount",
                expiryAlertService.getExpiredCount());
        model.addAttribute("expiringSoonCount",
                expiryAlertService.getExpiringSoonCount());
    }
}
