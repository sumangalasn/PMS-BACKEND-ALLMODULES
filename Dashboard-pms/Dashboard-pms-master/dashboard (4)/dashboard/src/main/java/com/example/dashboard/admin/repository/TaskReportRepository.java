package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.TaskReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskReportRepository extends JpaRepository<TaskReport, Long> {
    List<TaskReport> findByProjectName(String projectName);
    List<TaskReport> findByStartDateBetween(LocalDate start, LocalDate end);
}
