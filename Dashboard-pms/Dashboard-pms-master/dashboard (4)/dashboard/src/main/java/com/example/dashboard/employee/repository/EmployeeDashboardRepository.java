package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeDashboardRepository extends JpaRepository<EmployeeDashboard, Long> {
}
