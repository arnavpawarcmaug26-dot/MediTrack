package com.meditrack.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.meditrack.dto.ExpiryAlertDTO;
import com.meditrack.entities.Medicine;
import com.meditrack.repository.MedicineRepository;

@Service
public class ExpiryAlertServiceImpl {

    private final MedicineRepository medicineRepository;

    public ExpiryAlertServiceImpl(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public List<ExpiryAlertDTO> getAllExpiryAlerts() {
        LocalDate today = LocalDate.now();
        LocalDate lastAlertDate = today.plusDays(30);

        return medicineRepository.findAll().stream()
                .filter(m -> m.getExpiryDate() != null)
                .filter(m -> !m.getExpiryDate().isAfter(lastAlertDate))
                .map(m -> toDTO(m, today))
                .toList();
    }

    public List<ExpiryAlertDTO> getExpiredMedicines() {
        LocalDate today = LocalDate.now();

        return medicineRepository.findAll().stream()
                .filter(m -> m.getExpiryDate() != null)
                .filter(m -> m.getExpiryDate().isBefore(today))
                .map(m -> toDTO(m, today))
                .toList();
    }

    public List<ExpiryAlertDTO> getExpiringSoonMedicines() {
        LocalDate today = LocalDate.now();
        LocalDate lastAlertDate = today.plusDays(30);

        return medicineRepository.findAll().stream()
                .filter(m -> m.getExpiryDate() != null)
                .filter(m -> !m.getExpiryDate().isBefore(today))
                .filter(m -> !m.getExpiryDate().isAfter(lastAlertDate))
                .map(m -> toDTO(m, today))
                .toList();
    }

    private ExpiryAlertDTO toDTO(Medicine medicine, LocalDate today) {
        LocalDate expiryDate = medicine.getExpiryDate();
        long daysRemaining = ChronoUnit.DAYS.between(today, expiryDate);

        String status = expiryDate.isBefore(today)
                ? "EXPIRED"
                : "EXPIRING_SOON";

        return new ExpiryAlertDTO(
                medicine.getId(),
                medicine.getMedicineName(),
                medicine.getManufacturer(),
                expiryDate,
                medicine.getStock(),
                status,
                daysRemaining
        );
    }

    public long getExpiredCount() {
        return getExpiredMedicines().size();
    }

    public long getExpiringSoonCount() {
        return getExpiringSoonMedicines().size();
    }
}
