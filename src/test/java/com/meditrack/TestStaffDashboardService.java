package com.meditrack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.meditrack.dto.StaffDashboardDTO;
import com.meditrack.service.StaffDashboardService;

@SpringBootTest
class TestStaffDashboardService {

	@Autowired
	private StaffDashboardService staffDashboardService;

	@Test
	void testGetDashboardDetails() {

		StaffDashboardDTO dashboard =
				staffDashboardService.getDashboardDetails();

		System.out.println("\n===== STAFF DASHBOARD =====");

		System.out.println("Total Medicines : "
				+ dashboard.getTotalMedicines());

		System.out.println("Total Categories : "
				+ dashboard.getTotalCategories());

		System.out.println("Total Available Stock : "
				+ dashboard.getTotalAvailableStock());

		System.out.println("Low Stock Medicines : "
				+ dashboard.getLowStockMedicines());

		System.out.println("Expired Medicines : "
				+ dashboard.getExpiredMedicines());

		System.out.println("Medicines Nearing Expiry : "
				+ dashboard.getMedicinesNearingExpiry());

		System.out.println("=========================");
	}

	@Test
	void testDashboardCalculations() {

		StaffDashboardDTO dashboard =
				staffDashboardService.getDashboardDetails();

		assertEquals(10L, dashboard.getTotalMedicines());
		assertEquals(4L, dashboard.getTotalCategories());
		assertEquals(429L, dashboard.getTotalAvailableStock());
		assertEquals(3L, dashboard.getLowStockMedicines());
		assertEquals(2L, dashboard.getExpiredMedicines());
		assertEquals(3L, dashboard.getMedicinesNearingExpiry());

		System.out.println("\nAll staff dashboard calculations are correct!");
	}
}