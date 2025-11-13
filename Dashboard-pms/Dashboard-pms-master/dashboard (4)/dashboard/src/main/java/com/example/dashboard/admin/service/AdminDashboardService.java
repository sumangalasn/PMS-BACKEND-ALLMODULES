package com.example.dashboard.admin.service;

import com.example.dashboard.admin.repository.AdminDashboardRepository;
import com.example.dashboard.admin.dto.response.AdminDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdminDashboardService {

    private final AdminDashboardRepository repo;

    public AdminDashboardResponse getDashboardStats() {
        return buildDashboardResponse();
    }

    @Transactional
    public AdminDashboardResponse refreshDashboard() {
        return buildDashboardResponse();
    }

    private AdminDashboardResponse buildDashboardResponse() {
        return AdminDashboardResponse.builder()
                .totalClients(safeInt(repo.countClients()))
                .totalEmployees(safeInt(repo.countEmployees()))
                .totalProjects(safeInt(repo.countProjects()))
                .totalPaidInvoices(safeInt(repo.countPaidInvoices()))
                .totalHoursLogged(safeInt(repo.sumHoursLogged()))
                .totalPendingTasks(safeInt(repo.countPendingTasks()))
                .totalCompletedTasks(safeInt(repo.countCompletedTasks()))
                .todayAttendancePercentage(safeDecimal(repo.getTodayAttendancePercentage()))
                .resolvedTickets(safeInt(repo.countResolvedTickets()))
                .unresolvedTickets(safeInt(repo.countUnresolvedTickets()))
                .recentEarnings(safeDecimal(repo.sumRecentEarnings()))
                .build();
    }
    private int safeInt(Number value) {
        return value != null ? value.intValue() : 0;
    }
    private BigDecimal safeDecimal(Number value) {
        if (value == null) return BigDecimal.ZERO;
        return BigDecimal.valueOf(value.doubleValue());
    }
}
