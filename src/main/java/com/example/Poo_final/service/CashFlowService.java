package com.example.Poo_final.service;

import com.example.Poo_final.model.CashFlow;
import com.example.Poo_final.model.Expense;
import com.example.Poo_final.repository.CashFlowRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class CashFlowService {
    private final CashFlowRepository repository;

    public CashFlowService(CashFlowRepository repository) {
        this.repository = repository;
    }

    public List<CashFlow> getCashFlowsByType(String type) {
        return repository.findByType(type);
    }

    public List<CashFlow> getCashFlowsByUserId(String userId) {
        return repository.findByUserId(userId);
    }

    public Expense createExpense(Expense expense) {
        Expense expenseToSave = new Expense(
                null,
                Instant.now(),
                expense.amount(),
                expense.userId(),
                expense.reason(),
                expense.frequency()
        );
        return repository.saveExpense(expenseToSave);
    }

    public BigDecimal getBalance() {
        return repository.calculateBalance();
    }
}
