package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "income_expense_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeExpenseReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private Double income;
    private Double expense;
    private String currency;

    @Column(name = "total_income", nullable = true)
    private Double totalIncome;

    @Column(name = "total_expense", nullable = true)
    private Double totalExpense;
}
