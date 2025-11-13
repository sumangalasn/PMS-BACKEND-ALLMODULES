package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.FinanceReportRequest;
import com.example.dashboard.admin.dto.response.FinanceReportResponse;
import com.example.dashboard.admin.entity.FinanceReport;
import com.example.dashboard.admin.service.FinanceReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/finance")
@RequiredArgsConstructor
public class FinanceReportController {

    private final FinanceReportService financeReportService;

    @PostMapping("/filter")
    public FinanceReportResponse getFilteredReport(@RequestBody FinanceReportRequest request) {
        return financeReportService.getFilteredReport(request);
    }
    @PostMapping
    public FinanceReport createReport(@RequestBody FinanceReport report) {
        return financeReportService.createReport(report);
    }

    @GetMapping
    public List<FinanceReport> getAllReports() {
        return financeReportService.getAllReports();
    }

    @GetMapping("/{id}")
    public FinanceReport getReportById(@PathVariable Long id) {
        return financeReportService.getReportById(id);
    }

    @PutMapping("/{id}")
    public FinanceReport updateReport(@PathVariable Long id, @RequestBody FinanceReport report) {
        return financeReportService.updateReport(id, report);
    }

    @DeleteMapping("/{id}")
    public void deleteReport(@PathVariable Long id) {
        financeReportService.deleteReport(id);
    }
}
