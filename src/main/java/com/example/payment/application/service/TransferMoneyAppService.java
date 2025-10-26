package com.example.payment.application.service;

import com.example.payment.application.port.in.TransferMoneyUseCase;
import com.example.payment.application.port.out.AccountRepository;
import com.example.payment.application.port.out.TransactionRepository;
import com.example.payment.domain.model.Account;
import com.example.payment.domain.model.Transaction;
import com.example.payment.domain.service.AccountService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class TransferMoneyAppService implements TransferMoneyUseCase {
    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;
    private final AccountService accountService;

    public TransferMoneyAppService(AccountRepository accountRepo, TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
        this.accountService = new AccountService();
    }

    @Override
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        Account from = accountRepo.findById(fromId).orElseThrow();
        Account to = accountRepo.findById(toId).orElseThrow();

        accountService.transfer(from, to, amount);

        accountRepo.save(from);
        accountRepo.save(to);

        txRepo.save(new Transaction(fromId, toId, amount));
    }
}
