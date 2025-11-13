package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByReportType(String reportType);

    List<Report> findByStartDateBetween(LocalDateTime start, LocalDateTime end);
}
