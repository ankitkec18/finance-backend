package com.finance.backend.controller;

import com.finance.backend.model.FinancialRecord;
import com.finance.backend.repository.FinancialRecordRepository;
import org.springframework.web.bind.annotation.*;
import com.finance.backend.dto.FinancialRecordDTO;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {

    private final FinancialRecordRepository repository;

    public FinancialRecordController(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public FinancialRecord create(@Valid @RequestBody FinancialRecordDTO dto) {

        FinancialRecord record = new FinancialRecord();

        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNotes(dto.getNotes());

        return repository.save(record);
    }

    // GET ALL
    @GetMapping
    public List<FinancialRecord> getAll() {
        return repository.findAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public FinancialRecord getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public FinancialRecord update(@PathVariable Long id, @RequestBody FinancialRecord updated) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(updated.getAmount());
        record.setType(updated.getType());
        record.setCategory(updated.getCategory());
        record.setDate(updated.getDate());
        record.setNotes(updated.getNotes());

        return repository.save(record);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "Deleted successfully";
    }

    // 🔥 DASHBOARD API (NEW - IMPORTANT)
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {

        List<FinancialRecord> list = repository.findAll();

        double income = 0;
        double expense = 0;

        for (FinancialRecord r : list) {

            if (r.getAmount() == null || r.getType() == null) {
                continue; // skip bad data
            }

            if (r.getType().equalsIgnoreCase("INCOME")) {
                income += r.getAmount();
            } else {
                expense += r.getAmount();
            }
        }

        Map<String, Double> map = new HashMap<>();
        map.put("income", income);
        map.put("expense", expense);
        map.put("balance", income - expense);

        return map;
    }
}