package com.meditrack.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.meditrack.entities.Medicine;
import com.meditrack.repository.MedicineRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    @Override
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    @Override
    public List<Medicine> searchMedicines(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return medicineRepository.findAll();
        }

        String search = keyword.trim().toLowerCase();

        return medicineRepository.findAll().stream()
                .filter(m ->
                        (m.getMedicineName() != null && m.getMedicineName().toLowerCase().contains(search))
                        || (m.getManufacturer() != null && m.getManufacturer().toLowerCase().contains(search))
                        || (m.getCategory() != null && m.getCategory().name().toLowerCase().contains(search)))
                .toList();
    }

    @Override
    public Optional<Medicine> getMedicineById(Long id) {
        return medicineRepository.findById(id);
    }

    @Override
    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @Override
    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }
}