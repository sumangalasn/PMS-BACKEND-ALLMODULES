package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, Long> {
    List<EmployeeProject> findByClientName(String clientName);
    List<EmployeeProject> findByStatus(String status);
}
