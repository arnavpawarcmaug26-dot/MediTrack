package com.meditrack;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.meditrack.dto.AdminDashboardDTO;
import com.meditrack.dto.StaffDetailsDTO;
import com.meditrack.service.AdminDashboardService;
import static org.junit.jupiter.api.Assertions.assertEquals;
@SpringBootTest
class TestAdminDashboardService {

    @Autowired
    private AdminDashboardService adminDashboardService;

    @Test
    void testGetDashboardDetails() {

        AdminDashboardDTO dashboard =
                adminDashboardService.getDashboardDetails();

        System.out.println("\n===== ADMIN DASHBOARD =====");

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

        System.out.println("\n===== STAFF DETAILS =====");

        for (StaffDetailsDTO staff : dashboard.getStaffDetails()) {

            System.out.println("Staff ID : "
                    + staff.getStaffId());

            System.out.println("Staff Name : "
                    + staff.getStaffName());

            System.out.println("-------------------------");
        }

        System.out.println("Total Staff Members : "
                + dashboard.getStaffDetails().size());

        System.out.println("=========================");
    }
    @Test
    void testDashboardCalculations() {

        AdminDashboardDTO dashboard =
                adminDashboardService.getDashboardDetails();

        assertEquals(10L, dashboard.getTotalMedicines());

        assertEquals(4L, dashboard.getTotalCategories());

        assertEquals(429L, dashboard.getTotalAvailableStock());

        assertEquals(3L, dashboard.getLowStockMedicines());

        assertEquals(2L, dashboard.getExpiredMedicines());

        assertEquals(3L, dashboard.getMedicinesNearingExpiry());

        assertEquals(4, dashboard.getStaffDetails().size());

        System.out.println("\nAll dashboard calculations are correct!");
    }

}