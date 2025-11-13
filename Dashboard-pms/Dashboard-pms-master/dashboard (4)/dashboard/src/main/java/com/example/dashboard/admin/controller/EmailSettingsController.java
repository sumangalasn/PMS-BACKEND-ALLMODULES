package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.EmailSettingsRequest;
import com.example.dashboard.admin.dto.response.EmailSettingsResponse;
import com.example.dashboard.admin.service.EmailSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/email-settings")
@RequiredArgsConstructor
public class EmailSettingsController {

    private final EmailSettingsService service;

    @PostMapping
    public ResponseEntity<EmailSettingsResponse> createSettings(@RequestBody EmailSettingsRequest request) {
        return ResponseEntity.ok(service.createSettings(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmailSettingsResponse> updateSettings(@PathVariable Long id, @RequestBody EmailSettingsRequest request) {
        return ResponseEntity.ok(service.updateSettings(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmailSettingsResponse> getSettings(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSettings(id));
    }

    @GetMapping
    public ResponseEntity<List<EmailSettingsResponse>> getAllSettings() {
        return ResponseEntity.ok(service.getAllSettings());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSettings(@PathVariable Long id) {
        service.deleteSettings(id);
        return ResponseEntity.noContent().build();
    }
}
