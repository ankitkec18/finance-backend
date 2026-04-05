package com.finance.backend.repository;


import com.finance.backend.model.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
    List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);
    List<FinancialRecord> findByCategory(String category);
    List<FinancialRecord> findByType(String type);
}