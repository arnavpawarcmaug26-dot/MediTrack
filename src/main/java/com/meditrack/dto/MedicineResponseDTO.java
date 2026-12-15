package com.meditrack.dto;

import java.time.LocalDate;

import com.meditrack.entities.MedicineCategory;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicineResponseDTO {

    private Long id;
    private String medicineName;
    private String manufacturer;
    private MedicineCategory category;
    private LocalDate expiryDate;
    private int stock;
    private int stockThreshold;
}