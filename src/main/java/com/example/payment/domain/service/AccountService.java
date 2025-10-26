package com.example.payment.domain.service;

import com.example.payment.domain.model.Account;
import java.math.BigDecimal;

public class AccountService {
    public void transfer(Account from, Account to, BigDecimal amount) {
        from.debit(amount);
        to.credit(amount);
    }
}
