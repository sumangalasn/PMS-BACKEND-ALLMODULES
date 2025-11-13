package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.TimeLogRequest;
import com.example.dashboard.admin.dto.response.TimeLogResponse;
import com.example.dashboard.admin.service.TimeLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/time-logs")
@RequiredArgsConstructor
public class TimeLogController {

    private final TimeLogService timeLogService;

    @PostMapping
    public ResponseEntity<TimeLogResponse> createTimeLog(@RequestBody TimeLogRequest request) {
        return ResponseEntity.ok(timeLogService.createTimeLog(request));
    }

    @GetMapping
    public ResponseEntity<List<TimeLogResponse>> getAllTimeLogs() {
        return ResponseEntity.ok(timeLogService.getAllTimeLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TimeLogResponse> getTimeLogById(@PathVariable Long id) {
        return ResponseEntity.ok(timeLogService.getTimeLogById(id));
    }

    @GetMapping("/project/{projectName}")
    public ResponseEntity<List<TimeLogResponse>> getTimeLogsByProject(@PathVariable String projectName) {
        return ResponseEntity.ok(timeLogService.getTimeLogsByProject(projectName));
    }

    @GetMapping("/employee/{employeeName}")
    public ResponseEntity<List<TimeLogResponse>> getTimeLogsByEmployee(@PathVariable String employeeName) {
        return ResponseEntity.ok(timeLogService.getTimeLogsByEmployee(employeeName));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimeLogResponse> updateTimeLog(
            @PathVariable Long id, @RequestBody TimeLogRequest request) {
        return ResponseEntity.ok(timeLogService.updateTimeLog(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTimeLog(@PathVariable Long id) {
        timeLogService.deleteTimeLog(id);
        return ResponseEntity.ok("Time log deleted successfully");
    }
}
