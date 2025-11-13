package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeAttendanceRequest;
import com.example.dashboard.employee.dto.response.EmployeeAttendanceResponse;
import com.example.dashboard.employee.service.EmployeeAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/employee/attendance")
@RequiredArgsConstructor
public class EmployeeAttendanceController {

    private final EmployeeAttendanceService service;

    @PostMapping
    public EmployeeAttendanceResponse markAttendance(@RequestBody EmployeeAttendanceRequest request) {
        return service.markAttendance(request);
    }

    @GetMapping("/{id}")
    public EmployeeAttendanceResponse getAttendanceById(@PathVariable Long id) {
        return service.getAttendanceById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeAttendanceResponse> getByEmployee(@PathVariable Long employeeId) {
        return service.getAttendanceByEmployee(employeeId);
    }

    @GetMapping("/range/{employeeId}")
    public List<EmployeeAttendanceResponse> getBetweenDates(
            @PathVariable Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return service.getAttendanceBetweenDates(employeeId, start, end);
    }

    @DeleteMapping("/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        service.deleteAttendance(id);
        return "Attendance deleted successfully";
    }
}
