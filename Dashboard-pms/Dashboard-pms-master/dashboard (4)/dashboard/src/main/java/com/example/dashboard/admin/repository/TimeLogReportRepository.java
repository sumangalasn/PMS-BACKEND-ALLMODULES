package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.TimeLogReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TimeLogReportRepository extends JpaRepository<TimeLogReport, Long> {
    List<TimeLogReport> findByLogDateBetweenAndProjectName(LocalDate startDate, LocalDate endDate, String projectName);
    List<TimeLogReport> findByLogDateBetween(LocalDate startDate, LocalDate endDate);
}
