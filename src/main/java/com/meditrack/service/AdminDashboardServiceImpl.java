package com.meditrack.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.dto.AdminDashboardDTO;
import com.meditrack.dto.StaffDetailsDTO;
import com.meditrack.entities.User;
import com.meditrack.entities.UserRole;
import com.meditrack.repository.MedicineRepository;
import com.meditrack.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class AdminDashboardServiceImpl
        implements AdminDashboardService {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public AdminDashboardDTO getDashboardDetails() {

        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(15);

        // 1. Total medicines
        long totalMedicines = medicineRepository.count();

        // 2. Total categories
        long totalCategories =
                medicineRepository.countTotalCategories();

        // 3. Total available stock
        long totalAvailableStock =
                medicineRepository.getTotalAvailableStock(today);

        // 4. Low stock medicines
        long lowStockMedicines =
                medicineRepository.countLowStockMedicines();

        // 5. Expired medicines
        long expiredMedicines =
                medicineRepository.countExpiredMedicines(today);

        // 6. Medicines nearing expiry
        long medicinesNearingExpiry =
                medicineRepository.countMedicinesNearingExpiry(
                        today, endDate);

        // 7. Fetch staff details
        List<User> staffList =
                userRepository.findByRole(UserRole.ROLE_STAFF);

        List<StaffDetailsDTO> staffDetails = new ArrayList<>();

        for (User user : staffList) {

            StaffDetailsDTO staff = new StaffDetailsDTO(
                    user.getId(),
                    user.getFullName());

            staffDetails.add(staff);
        }

        // Return complete admin dashboard details
        return new AdminDashboardDTO(
                totalMedicines,
                totalCategories,
                totalAvailableStock,
                lowStockMedicines,
                expiredMedicines,
                medicinesNearingExpiry,
                staffDetails);
    }

}