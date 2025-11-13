package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {
    List<TimeLog> findByProjectName(String projectName);
    List<TimeLog> findByEmployeeName(String employeeName);
}
