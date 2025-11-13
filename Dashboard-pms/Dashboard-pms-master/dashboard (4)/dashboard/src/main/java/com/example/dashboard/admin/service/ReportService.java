package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.ReportRequest;
import com.example.dashboard.admin.dto.response.ReportResponse;
import com.example.dashboard.admin.entity.Report;
import com.example.dashboard.admin.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportResponse generateReport(ReportRequest req) {

        // Dummy data simulation - replace this with logic that fetches from other entities
        double totalIncome = Math.random() * 10000;
        double totalExpense = Math.random() * 5000;
        double totalHours = Math.random() * 200;
        int completedTasks = (int) (Math.random() * 10);
        int totalTasks = completedTasks + (int) (Math.random() * 5);

        Report report = Report.builder()
                .reportType(req.getReportType())
                .startDate(req.getStartDate())
                .endDate(req.getEndDate())
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .netProfit(totalIncome - totalExpense)
                .totalTasks(totalTasks)
                .completedTasks(completedTasks)
                .pendingTasks(totalTasks - completedTasks)
                .totalHoursLogged(totalHours)
                .currency(req.getCurrency())
                .build();

        reportRepository.save(report);

        return mapToResponse(report);
    }

    public List<ReportResponse> getAllReports() {
        return reportRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ReportResponse> getReportsByType(String reportType) {
        return reportRepository.findByReportType(reportType).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReportResponse mapToResponse(Report report) {
        return ReportResponse.builder()
                .id(report.getId())
                .reportType(report.getReportType())
                .startDate(report.getStartDate())
                .endDate(report.getEndDate())
                .totalIncome(report.getTotalIncome())
                .totalExpense(report.getTotalExpense())
                .netProfit(report.getNetProfit())
                .totalTasks(report.getTotalTasks())
                .completedTasks(report.getCompletedTasks())
                .pendingTasks(report.getPendingTasks())
                .totalHoursLogged(report.getTotalHoursLogged())
                .currency(report.getCurrency())
                .generatedAt(report.getGeneratedAt())
                .build();
    }
}
