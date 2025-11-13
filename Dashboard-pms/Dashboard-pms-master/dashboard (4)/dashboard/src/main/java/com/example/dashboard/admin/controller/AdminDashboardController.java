package com.example.dashboard.admin.controller;


import com.example.dashboard.admin.service.AdminDashboardService;
import com.example.dashboard.admin.dto.response.AdminDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final AdminDashboardService service;

    @GetMapping
    public ResponseEntity<AdminDashboardResponse> getAdminDashboard() {
        return ResponseEntity.ok(service.getDashboardStats());
    }

    @PostMapping("/refresh")
    public ResponseEntity<AdminDashboardResponse> refreshDashboard() {
        AdminDashboardResponse refreshedData = service.refreshDashboard();
        return ResponseEntity.ok(refreshedData);
    }
}
