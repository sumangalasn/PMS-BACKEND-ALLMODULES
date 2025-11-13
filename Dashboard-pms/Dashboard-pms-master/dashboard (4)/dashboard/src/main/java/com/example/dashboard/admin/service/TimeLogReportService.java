package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TimeLogReportRequest;
import com.example.dashboard.admin.dto.response.TimeLogReportResponse;
import com.example.dashboard.admin.entity.TimeLogReport;
import com.example.dashboard.admin.repository.TimeLogReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimeLogReportService {

    private final TimeLogReportRepository timeLogReportRepository;

    /**
     * Fetches time log reports based on date range and optional project name.
     */
    public List<TimeLogReportResponse> getTimeLogReport(TimeLogReportRequest request) {

        List<TimeLogReport> reports;

        if (request.getProjectName() != null && !request.getProjectName().isEmpty()) {
            reports = timeLogReportRepository.findByLogDateBetweenAndProjectName(
                    request.getStartDate(), request.getEndDate(), request.getProjectName());
        } else {
            reports = timeLogReportRepository.findByLogDateBetween(
                    request.getStartDate(), request.getEndDate());
        }

        return reports.stream()
                .map(report -> TimeLogReportResponse.builder()
                        .logDate(report.getLogDate())
                        .projectName(report.getProjectName())
                        .hoursLogged(report.getHoursLogged())
                        .employeeName(report.getEmployeeName())
                        .build())
                .collect(Collectors.toList());
    }

    /**
     * Optional alias method if your controller uses "generateReport"
     */
    public List<TimeLogReportResponse> generateReport(TimeLogReportRequest request) {
        return getTimeLogReport(request);
    }

    /**
     * Saves a new time log entry (if needed elsewhere in the app)
     */
    public TimeLogReport saveTimeLog(TimeLogReport report) {
        return timeLogReportRepository.save(report);
    }
}
