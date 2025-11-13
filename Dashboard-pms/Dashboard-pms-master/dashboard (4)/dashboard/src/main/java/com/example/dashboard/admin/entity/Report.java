package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reportType;          // e.g. Finance, Task, Income vs Expense, Time Log
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Double totalIncome;         // for finance/income reports
    private Double totalExpense;        // for finance/income reports
    private Double netProfit;           // computed: totalIncome - totalExpense

    private Integer totalTasks;         // for task reports
    private Integer completedTasks;
    private Integer pendingTasks;

    private Double totalHoursLogged;    // for time log reports
    private String currency;            // USD, INR, etc.

    private LocalDateTime generatedAt;

    @PrePersist
    public void onCreate() {
        this.generatedAt = LocalDateTime.now();
    }
}
