package com.example.payment.application.port.in;

import java.math.BigDecimal;

public interface TransferMoneyUseCase {
    void transfer(Long fromId, Long toId, BigDecimal amount);
}
