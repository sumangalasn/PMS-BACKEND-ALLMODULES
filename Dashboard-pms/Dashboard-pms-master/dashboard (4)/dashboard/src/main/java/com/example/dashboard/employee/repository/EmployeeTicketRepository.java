package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeTicket;
import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeTicketRepository extends JpaRepository<EmployeeTicket, Long> {
    List<EmployeeTicket> findByEmployeeId(Long employeeId);
    List<EmployeeTicket> findByStatus(EmployeeTicketStatus status);
}
