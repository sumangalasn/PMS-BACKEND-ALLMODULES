package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.IncomeExpenseReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeExpenseReportRepository extends JpaRepository<IncomeExpenseReport, Long> {

    @Query("""
        SELECT r FROM IncomeExpenseReport r
        WHERE r.date BETWEEN :startDate AND :endDate
          AND (:currency IS NULL OR r.currency = :currency)
        ORDER BY r.date ASC
    """)
    List<IncomeExpenseReport> findByDateRange(LocalDate startDate, LocalDate endDate, String currency);

    @Query("""
        SELECT COALESCE(SUM(r.income), 0) FROM IncomeExpenseReport r
        WHERE r.date BETWEEN :startDate AND :endDate
          AND (:currency IS NULL OR r.currency = :currency)
    """)
    Double sumIncome(LocalDate startDate, LocalDate endDate, String currency);

    @Query("""
        SELECT COALESCE(SUM(r.expense), 0) FROM IncomeExpenseReport r
        WHERE r.date BETWEEN :startDate AND :endDate
          AND (:currency IS NULL OR r.currency = :currency)
    """)
    Double sumExpense(LocalDate startDate, LocalDate endDate, String currency);
}
