package com.financeapp.financedashboard.service;

import java.util.*;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.financeapp.financedashboard.model.FinancialRecord;
import com.financeapp.financedashboard.model.RecordType;
import com.financeapp.financedashboard.repository.RecordRepository;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final RecordRepository repo;

    public double getTotalIncome() {
        return repo.findByType(RecordType.INCOME)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double getTotalExpense() {
        return repo.findByType(RecordType.EXPENSE)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double getNetBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public Map<String, Double> categoryWise() {
        List<FinancialRecord> records = repo.findAll();
        Map<String, Double> map = new HashMap<>();

        for (FinancialRecord r : records) {
            map.put(r.getCategory(),
                map.getOrDefault(r.getCategory(), 0.0) + r.getAmount());
        }
        return map;
    }
}
