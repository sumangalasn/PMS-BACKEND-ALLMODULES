package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.FinanceReportRequest;
import com.example.dashboard.admin.dto.response.FinanceReportResponse;
import com.example.dashboard.admin.entity.FinanceReport;
import com.example.dashboard.admin.repository.FinanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinanceReportService {

    private final FinanceReportRepository financeReportRepository;

    // ✅ Create / Add Report
    public FinanceReport createReport(FinanceReport report) {
        return financeReportRepository.save(report);
    }

    // ✅ Get all reports
    public List<FinanceReport> getAllReports() {
        return financeReportRepository.findAll();
    }

    // ✅ Get by ID
    public FinanceReport getReportById(Long id) {
        return financeReportRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Finance report not found with ID: " + id));
    }

    // ✅ Update
    public FinanceReport updateReport(Long id, FinanceReport updated) {
        FinanceReport existing = getReportById(id);
        existing.setDate(updated.getDate());
        existing.setEarnings(updated.getEarnings());
        existing.setCurrency(updated.getCurrency());
        existing.setDescription(updated.getDescription());
        return financeReportRepository.save(existing);
    }

    // ✅ Delete
    public void deleteReport(Long id) {
        if (!financeReportRepository.existsById(id)) {
            throw new NoSuchElementException("Finance report not found with ID: " + id);
        }
        financeReportRepository.deleteById(id);
    }

    // ✅ Filtered Report for Dashboard / Chart
    public FinanceReportResponse getFilteredReport(FinanceReportRequest request) {
        List<FinanceReport> reports = financeReportRepository.findByDateRangeAndCurrency(
                request.getStartDate(), request.getEndDate(), request.getCurrency());

        double totalEarnings = financeReportRepository.getTotalEarnings(
                request.getStartDate(), request.getEndDate(), request.getCurrency());

        List<FinanceReportResponse.FinanceData> financeDataList = reports.stream()
                .map(f -> FinanceReportResponse.FinanceData.builder()
                        .date(f.getDate().toString())
                        .earnings(f.getEarnings())
                        .currency(f.getCurrency())
                        .description(f.getDescription())
                        .build())
                .collect(Collectors.toList());

        return FinanceReportResponse.builder()
                .totalRecords(reports.size())
                .totalEarnings(totalEarnings)
                .currency(request.getCurrency())
                .financeDataList(financeDataList)
                .build();
    }
}
