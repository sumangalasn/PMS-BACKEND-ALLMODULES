package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeStickyNote;
import com.example.dashboard.employee.entity.EmployeeStickyNoteStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeStickyNoteRepository extends JpaRepository<EmployeeStickyNote, Long> {
    List<EmployeeStickyNote> findByEmployeeId(Long employeeId);
    List<EmployeeStickyNote> findByStatus(EmployeeStickyNoteStatus status);
}
