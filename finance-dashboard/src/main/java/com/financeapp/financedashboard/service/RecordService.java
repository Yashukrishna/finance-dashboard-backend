package com.financeapp.financedashboard.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.financeapp.financedashboard.model.FinancialRecord;
import com.financeapp.financedashboard.repository.RecordRepository;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final RecordRepository recordRepo;

    public FinancialRecord create(FinancialRecord record) {
        return recordRepo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return recordRepo.findAll();
    }

    public FinancialRecord update(Long id, FinancialRecord updated) {
        FinancialRecord record = recordRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(updated.getAmount());
        record.setType(updated.getType());
        record.setCategory(updated.getCategory());
        record.setDate(updated.getDate());
        record.setNote(updated.getNote());

        return recordRepo.save(record);
    }

    public void delete(Long id) {
        recordRepo.deleteById(id);
    }
}
