package com.meditrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.meditrack.entities.Medicine;
import com.meditrack.entities.MedicineCategory;
import com.meditrack.service.MedicineService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    // READ ALL
    @GetMapping
    public String getAllMedicines(
            @RequestParam(name = "keyword", required = false) String keyword,
            Model model) {

        model.addAttribute("medicines",
                medicineService.searchMedicines(keyword));

        model.addAttribute("keyword", keyword);

        return "medicine/medlist";
    }

    // SHOW ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("medicine", new Medicine());

        model.addAttribute("categories",
                MedicineCategory.values());

        model.addAttribute("pageTitle", "Add Medicine");

        return "medicine/medicine-form";
    }

    // CREATE / UPDATE
    @PostMapping("/save")
    public String saveMedicine(
            @ModelAttribute("medicine") Medicine medicine,
            RedirectAttributes redirectAttributes) {

        medicineService.saveMedicine(medicine);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Medicine saved successfully!");

        return "redirect:/medicines";
    }

    // SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String showEditForm(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        return medicineService.getMedicineById(id)
                .map(medicine -> {

                    model.addAttribute("medicine", medicine);

                    model.addAttribute("categories",
                            MedicineCategory.values());

                    model.addAttribute("pageTitle", "Edit Medicine");

                    return "medicine/medicine-form";
                })
                .orElseGet(() -> {

                    redirectAttributes.addFlashAttribute(
                            "errorMessage", "Medicine not found!");

                    return "redirect:/medicines";
                });
    }

    // READ ONE
    @GetMapping("/{id}")
    public String viewMedicine(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        return medicineService.getMedicineById(id)
                .map(medicine -> {

                    model.addAttribute("medicine", medicine);

                    return "medicine/medicine-details";
                })
                .orElseGet(() -> {

                    redirectAttributes.addFlashAttribute(
                            "errorMessage", "Medicine not found!");

                    return "redirect:/medicines";
                });
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String deleteMedicine(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        if (medicineService.getMedicineById(id).isPresent()) {

            medicineService.deleteMedicine(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Medicine deleted successfully!");

        } else {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Medicine not found!");
        }

        return "redirect:/medicines";
    }
}