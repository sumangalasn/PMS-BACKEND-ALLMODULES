package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.AttendanceRequest;
import com.example.dashboard.admin.dto.response.AttendanceResponse;
import com.example.dashboard.admin.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<AttendanceResponse> markAttendance(@RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(attendanceService.markAttendance(request));
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceRecords(
            @PathVariable Long employeeId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(attendanceService.getAttendanceByEmployeeAndDateRange(employeeId, startDate, endDate));
    }

    @GetMapping("/summary/{employeeId}")
    public ResponseEntity<Map<String, Long>> getAttendanceSummary(
            @PathVariable Long employeeId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(attendanceService.getAttendanceSummary(employeeId, startDate, endDate));
    }
}
