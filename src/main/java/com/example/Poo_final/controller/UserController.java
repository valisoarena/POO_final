package com.example.Poo_final.controller;

import com.example.Poo_final.model.CashFlow;
import com.example.Poo_final.service.CashFlowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final CashFlowService service;

    public UserController(CashFlowService service) {
        this.service = service;
    }

    @GetMapping("/{id}/cash-flows")
    public List<CashFlow> getUserCashFlows(@PathVariable String id) {
        return service.getCashFlowsByUserId(id);
    }
}
