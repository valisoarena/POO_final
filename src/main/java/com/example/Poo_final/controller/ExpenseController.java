package com.example.Poo_final.controller;

import com.example.Poo_final.model.Expense;
import com.example.Poo_final.service.CashFlowService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final CashFlowService service;

    public ExpenseController(CashFlowService service) {
        this.service = service;
    }

    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return service.createExpense(expense);
    }
}
