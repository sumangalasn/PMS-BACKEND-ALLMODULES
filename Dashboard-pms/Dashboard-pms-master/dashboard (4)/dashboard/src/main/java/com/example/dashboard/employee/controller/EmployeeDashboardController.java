package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeDashboardRequest;
import com.example.dashboard.employee.dto.response.EmployeeDashboardResponse;
import com.example.dashboard.employee.service.EmployeeDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/employeedashboard")  // ✅ single clean base URL
@RequiredArgsConstructor
@CrossOrigin("*")
public class EmployeeDashboardController {

    private final EmployeeDashboardService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<EmployeeDashboardResponse> create(@RequestBody EmployeeDashboardRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDashboardResponse> update(@PathVariable Long id,
                                                            @RequestBody EmployeeDashboardRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDashboardResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<EmployeeDashboardResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
