package com.meditrack.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.dto.StaffDashboardDTO;
import com.meditrack.repository.MedicineRepository;

@Service
@Transactional(readOnly = true)
public class StaffDashboardServiceImpl
		implements StaffDashboardService {

	@Autowired
	private MedicineRepository medicineRepository;

	@Override
	public StaffDashboardDTO getDashboardDetails() {

		LocalDate today = LocalDate.now();
		LocalDate endDate = today.plusDays(15);

		long totalMedicines = medicineRepository.count();
		long totalCategories = medicineRepository.countTotalCategories();
		long totalAvailableStock = medicineRepository.getTotalAvailableStock(today);
		long lowStockMedicines = medicineRepository.countLowStockMedicines();
		long expiredMedicines = medicineRepository.countExpiredMedicines(today);
		long medicinesNearingExpiry = medicineRepository.countMedicinesNearingExpiry(today, endDate);

		return new StaffDashboardDTO(
				totalMedicines,
				totalCategories,
				totalAvailableStock,
				lowStockMedicines,
				expiredMedicines,
				medicinesNearingExpiry);
	}
}