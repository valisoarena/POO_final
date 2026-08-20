package com.example.Poo_final.model;

import java.math.BigDecimal;
import java.time.Instant;

public record CashFlow(String id,
                       Instant createdAt,
                       BigDecimal amount,
                       String userId,
                       String type,
                       String comment,
                       String reason,
                       ExpenseFrequency frequency 
){
};
