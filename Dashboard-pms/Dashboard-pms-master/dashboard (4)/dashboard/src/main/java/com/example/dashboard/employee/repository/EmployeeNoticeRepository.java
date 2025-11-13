package com.example.dashboard.employee.repository;


import com.example.dashboard.employee.entity.EmployeeNotice;
import com.example.dashboard.employee.entity.EmployeeNoticeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeNoticeRepository extends JpaRepository<EmployeeNotice, Long> {
    List<EmployeeNotice> findByStatus(EmployeeNoticeStatus status);
}
