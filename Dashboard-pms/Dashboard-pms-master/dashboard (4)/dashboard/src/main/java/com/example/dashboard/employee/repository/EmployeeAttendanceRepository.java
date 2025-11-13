package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmployeeAttendanceRepository extends JpaRepository<EmployeeAttendance, Long> {
    List<EmployeeAttendance> findByEmployeeId(Long employeeId);
    List<EmployeeAttendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate start, LocalDate end);
}
