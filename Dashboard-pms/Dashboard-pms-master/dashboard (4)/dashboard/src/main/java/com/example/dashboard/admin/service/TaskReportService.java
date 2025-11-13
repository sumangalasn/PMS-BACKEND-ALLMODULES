package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TaskReportRequest;
import com.example.dashboard.admin.dto.response.TaskReportResponse;
import com.example.dashboard.admin.entity.TaskReport;
import com.example.dashboard.admin.repository.TaskReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskReportService {

    private final TaskReportRepository taskReportRepository;

    public TaskReportResponse generateReport(TaskReportRequest request) {
        // Mock data for now; you can integrate actual task data later
        TaskReport report = TaskReport.builder()
                .projectName(request.getProjectName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalTasks(3)
                .completedTasks(1)
                .pendingTasks(2)
                .status("IN_PROGRESS")
                .generatedBy(request.getGeneratedBy())
                .build();

        taskReportRepository.save(report);
        return mapToResponse(report);
    }

    public List<TaskReportResponse> getAllReports() {
        return taskReportRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TaskReportResponse> getReportsByProject(String projectName) {
        return taskReportRepository.findByProjectName(projectName)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TaskReportResponse getReportById(Long id) {
        TaskReport report = taskReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task report not found with ID: " + id));
        return mapToResponse(report);
    }

    public List<TaskReportResponse> filterReports(LocalDate start, LocalDate end) {
        return taskReportRepository.findByStartDateBetween(start, end)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private TaskReportResponse mapToResponse(TaskReport report) {
        return TaskReportResponse.builder()
                .id(report.getId())
                .projectName(report.getProjectName())
                .startDate(report.getStartDate())
                .endDate(report.getEndDate())
                .totalTasks(report.getTotalTasks())
                .completedTasks(report.getCompletedTasks())
                .pendingTasks(report.getPendingTasks())
                .status(report.getStatus())
                .generatedBy(report.getGeneratedBy())
                .generatedDate(report.getGeneratedDate())
                .build();
    }
}
