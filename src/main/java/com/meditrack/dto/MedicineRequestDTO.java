package com.meditrack.dto;

import java.time.LocalDate;

import com.meditrack.entities.MedicineCategory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicineRequestDTO {

    @NotBlank(message = "Medicine name is required")
    private String medicineName;

    @NotBlank(message = "Manufacturer is required")
    private String manufacturer;

    @NotNull(message = "Category is required")
    private MedicineCategory category;

    @NotNull(message = "Expiry date is required")
    private LocalDate expiryDate;

    @Min(value = 0, message = "Stock cannot be negative")
    private int stock;

    @Min(value = 0, message = "Stock threshold cannot be negative")
    private int stockThreshold;
}