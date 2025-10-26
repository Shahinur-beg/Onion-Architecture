package com.example.payment.infrastructure.persistence;

import com.example.payment.application.port.out.TransactionRepository;
import com.example.payment.domain.model.Transaction;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class TransactionRepositoryAdapter implements TransactionRepository {
    private final List<Transaction> txs = new ArrayList<>();
    @Override
    public void save(Transaction t) { txs.add(t); }
}
