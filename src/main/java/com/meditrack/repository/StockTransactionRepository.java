package com.meditrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.meditrack.entities.StockTransaction;

public interface StockTransactionRepository
        extends JpaRepository<StockTransaction, Long> {

    @Query("SELECT st FROM StockTransaction st "
            + "JOIN FETCH st.medicine "
            + "JOIN FETCH st.user "
            + "ORDER BY st.transactionTime DESC, st.id DESC")
    List<StockTransaction> findAllTransactions();
}