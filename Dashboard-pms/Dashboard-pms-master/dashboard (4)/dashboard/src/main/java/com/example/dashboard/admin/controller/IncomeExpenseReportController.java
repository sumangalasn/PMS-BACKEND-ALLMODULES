package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.IncomeExpenseReportRequest;
import com.example.dashboard.admin.dto.response.IncomeExpenseReportResponse;
import com.example.dashboard.admin.entity.IncomeExpenseReport;
import com.example.dashboard.admin.service.IncomeExpenseReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/income-expense-report")
@RequiredArgsConstructor
public class IncomeExpenseReportController {

    private final IncomeExpenseReportService service;
    @PostMapping("/filter")
    public IncomeExpenseReportResponse getFilteredReport(@RequestBody IncomeExpenseReportRequest request) {
        return service.getFilteredReport(request);
    }
    @PostMapping
    public IncomeExpenseReport create(@RequestBody IncomeExpenseReport report) {
        return service.createReport(report);
    }

    @GetMapping
    public List<IncomeExpenseReport> getAll() {
        return service.getAllReports();
    }

    @GetMapping("/{id}")
    public IncomeExpenseReport getById(@PathVariable Long id) {
        return service.getReportById(id);
    }

    @PutMapping("/{id}")
    public IncomeExpenseReport update(@PathVariable Long id, @RequestBody IncomeExpenseReport report) {
        return service.updateReport(id, report);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteReport(id);
    }
}
