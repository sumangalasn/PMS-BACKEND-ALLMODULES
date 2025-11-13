package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeTaskCalendarRequest;
import com.example.dashboard.employee.dto.response.EmployeeTaskCalendarResponse;
import com.example.dashboard.employee.entity.EmployeeTaskCalendarStatus;
import com.example.dashboard.employee.service.EmployeeTaskCalendarService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/employee/tasks")
@RequiredArgsConstructor
public class EmployeeTaskCalendarController {

    private final EmployeeTaskCalendarService service;

    @PostMapping
    public EmployeeTaskCalendarResponse createTask(@RequestBody EmployeeTaskCalendarRequest request) {
        return service.createTask(request);
    }

    @GetMapping
    public List<EmployeeTaskCalendarResponse> getAllTasks() {
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public EmployeeTaskCalendarResponse getTaskById(@PathVariable Long id) {
        return service.getTaskById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeTaskCalendarResponse> getTasksByEmployee(@PathVariable Long employeeId) {
        return service.getTasksByEmployee(employeeId);
    }

    @GetMapping("/date")
    public List<EmployeeTaskCalendarResponse> getTasksByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getTasksByDate(date);
    }

    @GetMapping("/status/{status}")
    public List<EmployeeTaskCalendarResponse> getTasksByStatus(@PathVariable EmployeeTaskCalendarStatus status) {
        return service.getTasksByStatus(status);
    }

    @PutMapping("/{id}")
    public EmployeeTaskCalendarResponse updateTask(@PathVariable Long id,
                                                   @RequestBody EmployeeTaskCalendarRequest request) {
        return service.updateTask(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return "Task deleted successfully!";
    }
}
