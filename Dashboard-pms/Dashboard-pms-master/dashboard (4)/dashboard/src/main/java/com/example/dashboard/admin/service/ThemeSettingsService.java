package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.ThemeSettingsRequest;
import com.example.dashboard.admin.dto.response.ThemeSettingsResponse;
import com.example.dashboard.admin.entity.ThemeSettings;
import com.example.dashboard.admin.repository.ThemeSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ThemeSettingsService {

    private final ThemeSettingsRepository repository;

    // ✅ CREATE
    public ThemeSettingsResponse createTheme(ThemeSettingsRequest request) {
        ThemeSettings theme = ThemeSettings.builder()
                .themeType(request.getThemeType())
                .headerColor(request.getHeaderColor())
                .sidebarColor(request.getSidebarColor())
                .sidebarTextColor(request.getSidebarTextColor())
                .linkColor(request.getLinkColor())
                .build();

        repository.save(theme);
        return mapToResponse(theme);
    }

    // ✅ UPDATE
    public ThemeSettingsResponse updateTheme(Long id, ThemeSettingsRequest request) {
        ThemeSettings theme = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theme not found with id: " + id));

        theme.setThemeType(request.getThemeType());
        theme.setHeaderColor(request.getHeaderColor());
        theme.setSidebarColor(request.getSidebarColor());
        theme.setSidebarTextColor(request.getSidebarTextColor());
        theme.setLinkColor(request.getLinkColor());

        repository.save(theme);
        return mapToResponse(theme);
    }

    // ✅ GET BY ID
    public ThemeSettingsResponse getTheme(Long id) {
        ThemeSettings theme = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theme not found with id: " + id));
        return mapToResponse(theme);
    }

    // ✅ GET ALL
    public List<ThemeSettingsResponse> getAllThemes() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void deleteTheme(Long id) {
        repository.deleteById(id);
    }

    // ✅ ENTITY → RESPONSE MAPPER
    private ThemeSettingsResponse mapToResponse(ThemeSettings theme) {
        return ThemeSettingsResponse.builder()
                .id(theme.getId())
                .themeType(theme.getThemeType())
                .headerColor(theme.getHeaderColor())
                .sidebarColor(theme.getSidebarColor())
                .sidebarTextColor(theme.getSidebarTextColor())
                .linkColor(theme.getLinkColor())
                .build();
    }
}
