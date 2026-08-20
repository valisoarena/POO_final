package com.example.Poo_final.controller;

import com.example.Poo_final.model.CashFlow;
import com.example.Poo_final.service.CashFlowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cash-flows")
public class CashFlowController {
    private final CashFlowService service;

    public CashFlowController(CashFlowService service) {
        this.service = service;
    }

    @GetMapping
    public List<CashFlow> getCashFlows(@RequestParam String type) {
        return service.getCashFlowsByType(type);
    }
}
