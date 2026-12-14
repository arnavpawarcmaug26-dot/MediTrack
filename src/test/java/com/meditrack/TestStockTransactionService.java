package com.meditrack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.entities.StockTransaction;
import com.meditrack.service.StockTransactionService;

@SpringBootTest
@Transactional
public class TestStockTransactionService {

    @Autowired
    private StockTransactionService stockTransactionService;

    @Test
    void testGetAllTransactions() {

        List<StockTransaction> transactions =
                stockTransactionService.getAllTransactions();

        transactions.forEach(transaction -> {

            System.out.println(
                    "Transaction ID: " + transaction.getId());

            System.out.println(
                    "Medicine: " +
                    transaction.getMedicine().getMedicineName());

            System.out.println(
                    "Staff: " +
                    transaction.getUser().getFullName());

            System.out.println(
                    "Transaction Type: " +
                    transaction.getTransactionType());

            System.out.println(
                    "Quantity: " + transaction.getQuantity());

            System.out.println(
                    "Remarks: " + transaction.getRemarks());

            System.out.println("--------------------------");
        });

        assertEquals(4, transactions.size());
    }
}