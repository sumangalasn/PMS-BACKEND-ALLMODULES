package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.IncomeExpenseReportRequest;
import com.example.dashboard.admin.dto.response.IncomeExpenseReportResponse;
import com.example.dashboard.admin.entity.IncomeExpenseReport;
import com.example.dashboard.admin.repository.IncomeExpenseReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IncomeExpenseReportService {

    private final IncomeExpenseReportRepository repository;

    // ✅ Create new income/expense record
    public IncomeExpenseReport createReport(IncomeExpenseReport report) {

        // handle missing nullable columns gracefully
        if (report.getIncome() == null) {
            report.setIncome(0.0);
        }
        if (report.getExpense() == null) {
            report.setExpense(0.0);
        }

        // ✅ assign total fields (important for MySQL NOT NULL)
        if (report.getTotalIncome() == null) {
            report.setTotalIncome(report.getIncome());
        }
        if (report.getTotalExpense() == null) {
            report.setTotalExpense(report.getExpense());
        }

        return repository.save(report);
    }

    // ✅ Get all reports
    public List<IncomeExpenseReport> getAllReports() {
        return repository.findAll();
    }

    // ✅ Get report by ID
    public IncomeExpenseReport getReportById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Report not found with ID: " + id));
    }

    // ✅ Update existing report
    public IncomeExpenseReport updateReport(Long id, IncomeExpenseReport updated) {
        IncomeExpenseReport existing = getReportById(id);

        existing.setDate(updated.getDate());
        existing.setIncome(updated.getIncome() != null ? updated.getIncome() : 0.0);
        existing.setExpense(updated.getExpense() != null ? updated.getExpense() : 0.0);
        existing.setCurrency(updated.getCurrency());

        // update total fields
        existing.setTotalIncome(updated.getTotalIncome() != null ? updated.getTotalIncome() : existing.getIncome());
        existing.setTotalExpense(updated.getTotalExpense() != null ? updated.getTotalExpense() : existing.getExpense());

        return repository.save(existing);
    }

    // ✅ Delete report
    public void deleteReport(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Report not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    // ✅ Generate filtered report for dashboard
    public IncomeExpenseReportResponse getFilteredReport(IncomeExpenseReportRequest request) {
        List<IncomeExpenseReport> reports = repository.findByDateRange(
                request.getStartDate(), request.getEndDate(), request.getCurrency());

        double totalIncome = repository.sumIncome(request.getStartDate(), request.getEndDate(), request.getCurrency());
        double totalExpense = repository.sumExpense(request.getStartDate(), request.getEndDate(), request.getCurrency());

        List<IncomeExpenseReportResponse.IncomeExpenseData> chartData = reports.stream()
                .map(r -> IncomeExpenseReportResponse.IncomeExpenseData.builder()
                        .date(r.getDate().toString())
                        .income(r.getIncome())
                        .expense(r.getExpense())
                        .build())
                .collect(Collectors.toList());

        return IncomeExpenseReportResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .currency(request.getCurrency())
                .chartData(chartData)
                .build();
    }
}
