package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.AttendanceSettingsRequest;
import com.example.dashboard.admin.dto.response.AttendanceSettingsResponse;
import com.example.dashboard.admin.service.AttendanceSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/attendance-settings")
@RequiredArgsConstructor
public class AttendanceSettingsController {

    private final AttendanceSettingsService service;

    @PostMapping
    public ResponseEntity<AttendanceSettingsResponse> createSettings(@RequestBody AttendanceSettingsRequest request) {
        return ResponseEntity.ok(service.createSettings(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceSettingsResponse> updateSettings(@PathVariable Long id, @RequestBody AttendanceSettingsRequest request) {
        return ResponseEntity.ok(service.updateSettings(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceSettingsResponse> getSettings(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSettings(id));
    }

    @GetMapping
    public ResponseEntity<List<AttendanceSettingsResponse>> getAllSettings() {
        return ResponseEntity.ok(service.getAllSettings());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSettings(@PathVariable Long id) {
        service.deleteSettings(id);
        return ResponseEntity.noContent().build();
    }
}
