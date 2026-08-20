package com.example.Poo_final.model;

import java.math.BigDecimal;
import java.time.Instant;

public record CashFlow(String id,
                       Instant createdAt,
                       BigDecimal amount,
                       String userId,
                       String type, // "donation" ou "expense"
                       String comment, // Présent si donation
                       String reason, // Présent si expense
                       ExpenseFrequency frequency // Présent si expense
){
};
