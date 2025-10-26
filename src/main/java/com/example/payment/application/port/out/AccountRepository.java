package com.example.payment.application.port.out;

import com.example.payment.domain.model.Account;
import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findById(Long id);
    void save(Account account);
}
