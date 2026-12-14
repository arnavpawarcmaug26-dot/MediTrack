package com.meditrack.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meditrack.entities.Medicine;
import com.meditrack.entities.StockTransaction;
import com.meditrack.entities.TransactionType;
import com.meditrack.entities.User;
import com.meditrack.repository.MedicineRepository;
import com.meditrack.repository.StockTransactionRepository;
import com.meditrack.repository.UserRepository;

@Service
@Transactional
public class StockTransactionServiceImpl
        implements StockTransactionService {

    @Autowired
    private StockTransactionRepository stockTransactionRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<StockTransaction> getAllTransactions() {
        return stockTransactionRepository.findAllTransactions();
    }

    @Override
    public String performTransaction(Long medicineId, Long userId,
            TransactionType transactionType, int quantity,
            String remarks) {

        if (quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        if (transactionType == null) {
            throw new RuntimeException(
                    "Transaction type is required");
        }

        if (remarks != null && remarks.length() > 255) {
            throw new RuntimeException(
                    "Remarks cannot exceed 255 characters");
        }

        Medicine medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() ->
                        new RuntimeException("Medicine not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (medicine.getExpiryDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Medicine has expired");
        }

        if (transactionType == TransactionType.DISPENSE) {

            if (medicine.getStock() < quantity) {
                throw new RuntimeException(
                        "Insufficient medicine stock");
            }

            medicine.setStock(medicine.getStock() - quantity);

        } else if (transactionType == TransactionType.RESTOCK) {

            medicine.setStock(
                    Math.addExact(medicine.getStock(), quantity));
        }

        medicineRepository.save(medicine);

        StockTransaction transaction = new StockTransaction();

        transaction.setMedicine(medicine);
        transaction.setUser(user);
        transaction.setTransactionType(transactionType);
        transaction.setQuantity(quantity);
        transaction.setRemarks(remarks);

        stockTransactionRepository.save(transaction);

        return transactionType == TransactionType.DISPENSE
                ? "Medicine dispensed successfully"
                : "Medicine restocked successfully";
    }
}