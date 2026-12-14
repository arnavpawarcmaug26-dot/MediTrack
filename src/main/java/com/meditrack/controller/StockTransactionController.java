package com.meditrack.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.meditrack.entities.TransactionType;
import com.meditrack.entities.User;
import com.meditrack.repository.MedicineRepository;
import com.meditrack.repository.UserRepository;
import com.meditrack.service.StockTransactionService;

@Controller
@RequestMapping("/stock")
public class StockTransactionController {

    @Autowired
    private StockTransactionService stockTransactionService;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserRepository userRepository;

    public StockTransactionController() {
        System.out.println("in ctor of " + getClass());
    }

    @GetMapping("/transactions")
    public String getAllTransactions(Model model) {

        model.addAttribute("transactions",
                stockTransactionService.getAllTransactions());

        return "stock/transactions";
    }

    @GetMapping("/add")
    public String showTransactionForm(Model model) {

        model.addAttribute("medicines",
                medicineRepository.findAll());

        model.addAttribute("transactionTypes",
                TransactionType.values());

        return "stock/transaction-form";
    }

    @PostMapping("/add")
    public String performTransaction(
            @RequestParam Long medicineId,
            @RequestParam TransactionType transactionType,
            @RequestParam int quantity,
            @RequestParam(required = false) String remarks,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        if (principal == null) {
            return "redirect:/login";
        }

        try {

            User user = userRepository
                    .findByUsername(principal.getName())
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

            String message = stockTransactionService
                    .performTransaction(
                            medicineId,
                            user.getId(),
                            transactionType,
                            quantity,
                            remarks);

            redirectAttributes.addFlashAttribute(
                    "success", message);

            return "redirect:/stock/transactions";

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", "Unable to complete transaction. "
                    + "Please check the entered details.");

            return "redirect:/stock/add";
        }
    }
}