package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.FinanceReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface FinanceReportRepository extends JpaRepository<FinanceReport, Long> {

    @Query("""
        SELECT f FROM FinanceReport f
        WHERE f.date BETWEEN :startDate AND :endDate
          AND (:currency IS NULL OR f.currency = :currency)
        ORDER BY f.date ASC
    """)
    List<FinanceReport> findByDateRangeAndCurrency(LocalDate startDate, LocalDate endDate, String currency);

    @Query("""
        SELECT COALESCE(SUM(f.earnings), 0)
        FROM FinanceReport f
        WHERE f.date BETWEEN :startDate AND :endDate
          AND (:currency IS NULL OR f.currency = :currency)
    """)
    Double getTotalEarnings(LocalDate startDate, LocalDate endDate, String currency);
}
