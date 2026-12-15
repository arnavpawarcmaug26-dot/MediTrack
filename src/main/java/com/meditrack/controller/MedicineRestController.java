package com.meditrack.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.meditrack.dto.MedicineRequestDTO;
import com.meditrack.dto.MedicineResponseDTO;
import com.meditrack.entities.Medicine;
import com.meditrack.service.MedicineService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/medicines")
public class MedicineRestController {

    private final MedicineService medicineService;

    // Convert Entity to Response DTO
    private MedicineResponseDTO convertToDTO(Medicine medicine) {

        MedicineResponseDTO dto = new MedicineResponseDTO();

        dto.setId(medicine.getId());
        dto.setMedicineName(medicine.getMedicineName());
        dto.setManufacturer(medicine.getManufacturer());
        dto.setCategory(medicine.getCategory());
        dto.setExpiryDate(medicine.getExpiryDate());
        dto.setStock(medicine.getStock());
        dto.setStockThreshold(medicine.getStockThreshold());

        return dto;
    }

    // Convert Request DTO to Entity
    private Medicine convertToEntity(MedicineRequestDTO dto) {

        Medicine medicine = new Medicine();

        medicine.setMedicineName(dto.getMedicineName());
        medicine.setManufacturer(dto.getManufacturer());
        medicine.setCategory(dto.getCategory());
        medicine.setExpiryDate(dto.getExpiryDate());
        medicine.setStock(dto.getStock());
        medicine.setStockThreshold(dto.getStockThreshold());

        return medicine;
    }

    // GET ALL MEDICINES
    @GetMapping
    public ResponseEntity<List<MedicineResponseDTO>> getAllMedicines() {

        List<MedicineResponseDTO> medicines =
                medicineService.getAllMedicines()
                        .stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(medicines);
    }

    // GET MEDICINE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> getMedicineById(
            @PathVariable Long id) {

        return medicineService.getMedicineById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST - ADD MEDICINE
    @PostMapping
    public ResponseEntity<MedicineResponseDTO> addMedicine(
            @Valid @RequestBody MedicineRequestDTO dto) {

        Medicine medicine = convertToEntity(dto);

        Medicine savedMedicine = medicineService.saveMedicine(medicine);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(savedMedicine));
    }

    // PUT - UPDATE MEDICINE
    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponseDTO> updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineRequestDTO dto) {

        return medicineService.getMedicineById(id)
                .map(existingMedicine -> {

                    existingMedicine.setMedicineName(dto.getMedicineName());
                    existingMedicine.setManufacturer(dto.getManufacturer());
                    existingMedicine.setCategory(dto.getCategory());
                    existingMedicine.setExpiryDate(dto.getExpiryDate());
                    existingMedicine.setStock(dto.getStock());
                    existingMedicine.setStockThreshold(dto.getStockThreshold());

                    Medicine updatedMedicine =
                            medicineService.saveMedicine(existingMedicine);

                    return ResponseEntity.ok(convertToDTO(updatedMedicine));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE - DELETE MEDICINE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {

        if (medicineService.getMedicineById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        medicineService.deleteMedicine(id);

        return ResponseEntity.noContent().build();
    }
}