package com.example.payment.application.port.out;

import com.example.payment.domain.model.Transaction;

public interface TransactionRepository {
    void save(Transaction transaction);
}
