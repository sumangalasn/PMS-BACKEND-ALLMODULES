package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.TaskReportRequest;
import com.example.dashboard.admin.dto.response.TaskReportResponse;
import com.example.dashboard.admin.service.TaskReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/task-reports")
@RequiredArgsConstructor
public class TaskReportController {

    private final TaskReportService taskReportService;

    @PostMapping
    public ResponseEntity<TaskReportResponse> generateReport(@RequestBody TaskReportRequest request) {
        return ResponseEntity.ok(taskReportService.generateReport(request));
    }
    @GetMapping
    public ResponseEntity<List<TaskReportResponse>> getAllReports() {
        return ResponseEntity.ok(taskReportService.getAllReports());
    }
    @GetMapping("/project/{projectName}")
    public ResponseEntity<List<TaskReportResponse>> getReportsByProject(@PathVariable String projectName) {
        return ResponseEntity.ok(taskReportService.getReportsByProject(projectName));
    }
}
