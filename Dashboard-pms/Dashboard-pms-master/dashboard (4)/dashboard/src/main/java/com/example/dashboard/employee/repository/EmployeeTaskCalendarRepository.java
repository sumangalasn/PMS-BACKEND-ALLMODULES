package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeTaskCalendar;
import com.example.dashboard.employee.entity.EmployeeTaskCalendarStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmployeeTaskCalendarRepository extends JpaRepository<EmployeeTaskCalendar, Long> {
    List<EmployeeTaskCalendar> findByEmployeeId(Long employeeId);
    List<EmployeeTaskCalendar> findByStatus(EmployeeTaskCalendarStatus status);
    List<EmployeeTaskCalendar> findByDueDate(LocalDate dueDate);
}
