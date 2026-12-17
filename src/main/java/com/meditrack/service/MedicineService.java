package com.meditrack.service;

import java.util.List;
import java.util.Optional;

import com.meditrack.entities.Medicine;

public interface MedicineService {

    // Read all medicines
    List<Medicine> getAllMedicines();

    // Search medicines by keyword
    List<Medicine> searchMedicines(String keyword);

    // Read one medicine
    Optional<Medicine> getMedicineById(Long id);

    // Create or update medicine
    Medicine saveMedicine(Medicine medicine);

    // Delete medicine
    void deleteMedicine(Long id);
 
}