package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {

    private Long id;
    private String reportType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Double totalIncome;
    private Double totalExpense;
    private Double netProfit;

    private Integer totalTasks;
    private Integer completedTasks;
    private Integer pendingTasks;

    private Double totalHoursLogged;
    private String currency;
    private LocalDateTime generatedAt;
}
