package com.example.Poo_final.controller;

import com.example.Poo_final.service.CashFlowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/balance")
public class BalanceController {
    private final CashFlowService service;

    public BalanceController(CashFlowService service) {
        this.service = service;
    }

    @GetMapping
    public Map<String, BigDecimal> getBalance() {
        return Map.of("balance", service.getBalance());
    }

}
