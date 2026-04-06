package com.financeapp.financedashboard.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.financeapp.financedashboard.model.Role;
import com.financeapp.financedashboard.security.RoleBasedAccess;
import com.financeapp.financedashboard.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/summary")
    public Map<String, Object> summary(@RequestParam Role role) {
        RoleBasedAccess.checkAnalystOrAdmin(role);

        return Map.of(
                "totalIncome", service.getTotalIncome(),
                "totalExpense", service.getTotalExpense(),
                "netBalance", service.getNetBalance(),
                "categoryWise", service.categoryWise()
        );
    }
}
