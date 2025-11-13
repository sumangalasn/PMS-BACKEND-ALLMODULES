package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.ThemeSettingsRequest;
import com.example.dashboard.admin.dto.response.ThemeSettingsResponse;
import com.example.dashboard.admin.service.ThemeSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/theme-settings")
@RequiredArgsConstructor
public class ThemeSettingsController {

    private final ThemeSettingsService service;

    @PostMapping
    public ResponseEntity<ThemeSettingsResponse> createTheme(@RequestBody ThemeSettingsRequest request) {
        return ResponseEntity.ok(service.createTheme(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ThemeSettingsResponse> updateTheme(@PathVariable Long id, @RequestBody ThemeSettingsRequest request) {
        return ResponseEntity.ok(service.updateTheme(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ThemeSettingsResponse> getTheme(@PathVariable Long id) {
        return ResponseEntity.ok(service.getTheme(id));
    }
    @GetMapping
    public ResponseEntity<List<ThemeSettingsResponse>> getAllThemes() {
        return ResponseEntity.ok(service.getAllThemes());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheme(@PathVariable Long id) {
        service.deleteTheme(id);
        return ResponseEntity.noContent().build();
    }
}
