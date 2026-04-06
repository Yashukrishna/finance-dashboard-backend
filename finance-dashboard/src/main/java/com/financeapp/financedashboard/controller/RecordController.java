package com.financeapp.financedashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.financeapp.financedashboard.model.FinancialRecord;
import com.financeapp.financedashboard.model.Role;
import com.financeapp.financedashboard.security.RoleBasedAccess;
import com.financeapp.financedashboard.service.RecordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService service;

    
    @PostMapping
    public FinancialRecord create(@Valid @RequestBody FinancialRecord record,
                                  @RequestParam Role role) {
        RoleBasedAccess.checkAdmin(role);
        return service.create(record);
    }

    
    @GetMapping
    public List<FinancialRecord> getAll(@RequestParam Role role) {
        RoleBasedAccess.checkAnalystOrAdmin(role);
        return service.getAll();
    }

    
    @PutMapping("/{id}")
    public FinancialRecord update(@PathVariable Long id,
                                 @Valid @RequestBody FinancialRecord record,
                                 @RequestParam Role role) {
        RoleBasedAccess.checkAdmin(role);
        return service.update(id, record);
    }

    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id,
                         @RequestParam Role role) {
        RoleBasedAccess.checkAdmin(role);
        service.delete(id);
        return "Record deleted successfully";
    }
}