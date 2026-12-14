package com.meditrack.service;

import java.util.List;

import com.meditrack.entities.StockTransaction;
import com.meditrack.entities.TransactionType;

public interface StockTransactionService {

    List<StockTransaction> getAllTransactions();

    String performTransaction(Long medicineId, Long userId,
            TransactionType transactionType, int quantity,
            String remarks);
}