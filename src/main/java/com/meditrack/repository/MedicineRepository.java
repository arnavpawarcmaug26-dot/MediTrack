package com.meditrack.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.meditrack.entities.Medicine;

public interface MedicineRepository
        extends JpaRepository<Medicine, Long> {

    // 1. Total medicines
    // Using inherited count() method

    // 2. Total categories
    @Query("select count(distinct m.category) from Medicine m")
    long countTotalCategories();


    // 3. Total available stock
    @Query("select coalesce(sum(m.stock), 0) from Medicine m "
            + "where m.expiryDate >= :today")
    long getTotalAvailableStock(@Param("today") LocalDate today);


    // 4. Low stock medicines
    @Query("select count(m) from Medicine m "
            + "where m.stock < m.stockThreshold")
    long countLowStockMedicines();


    // 5. Expired medicines
    @Query("select count(m) from Medicine m "
            + "where m.expiryDate < :today")
    long countExpiredMedicines(@Param("today") LocalDate today);


    // 6. Medicines nearing expiry
    @Query("select count(m) from Medicine m "
            + "where m.expiryDate between :today and :endDate")
    long countMedicinesNearingExpiry(
            @Param("today") LocalDate today,
            @Param("endDate") LocalDate endDate);

}