package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.TimeLogReportRequest;
import com.example.dashboard.admin.dto.response.TimeLogReportResponse;
import com.example.dashboard.admin.service.TimeLogReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/time-log-report")
@RequiredArgsConstructor
public class TimeLogReportController {

    private final TimeLogReportService reportService;
    @PostMapping("/generate")
    public ResponseEntity<List<TimeLogReportResponse>> generateReport(
            @RequestBody TimeLogReportRequest request) {

        List<TimeLogReportResponse> response = reportService.generateReport(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveTimeLog(@RequestBody TimeLogReportRequest request) {
        return ResponseEntity.ok("Time log saved successfully");
    }
}
