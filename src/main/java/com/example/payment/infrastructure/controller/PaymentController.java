package com.example.payment.infrastructure.controller;

import com.example.payment.application.port.in.TransferMoneyUseCase;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final TransferMoneyUseCase useCase;

    public PaymentController(TransferMoneyUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/transfer")
    public Map<String,String> transfer(@RequestBody Map<String,String> body) {
        Long from = Long.parseLong(body.get("fromId"));
        Long to = Long.parseLong(body.get("toId"));
        BigDecimal amount = new BigDecimal(body.get("amount"));
        useCase.transfer(from, to, amount);
        return Map.of("status","success");
    }
}
