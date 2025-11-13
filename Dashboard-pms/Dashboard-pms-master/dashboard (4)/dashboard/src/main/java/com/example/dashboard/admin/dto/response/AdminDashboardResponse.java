package com.example.dashboard.admin.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class AdminDashboardResponse {
    private int totalClients;
    private int totalEmployees;
    private int totalProjects;
    private int totalPaidInvoices;
    private int totalHoursLogged;
    private int totalPendingTasks;
    private int totalCompletedTasks;
    private BigDecimal todayAttendancePercentage;
    private int resolvedTickets;
    private int unresolvedTickets;
    private BigDecimal recentEarnings;
}
