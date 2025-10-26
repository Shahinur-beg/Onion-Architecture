package com.example.payment.infrastructure.persistence;

import com.example.payment.application.port.out.AccountRepository;
import com.example.payment.domain.model.Account;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.*;

@Repository
public class AccountRepositoryAdapter implements AccountRepository {
    private final Map<Long, Account> db = new HashMap<>();

    public AccountRepositoryAdapter() {
        db.put(1L, new Account(1L, "A-100", BigDecimal.valueOf(1000)));
        db.put(2L, new Account(2L, "B-200", BigDecimal.valueOf(500)));
    }

    @Override
    public Optional<Account> findById(Long id) { return Optional.ofNullable(db.get(id)); }
    @Override
    public void save(Account account) { db.put(account.getId(), account); }
}
