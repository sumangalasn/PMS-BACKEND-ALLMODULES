package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Expense;
import com.example.dashboard.admin.entity.ExpenseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByStatus(ExpenseStatus status);
}

