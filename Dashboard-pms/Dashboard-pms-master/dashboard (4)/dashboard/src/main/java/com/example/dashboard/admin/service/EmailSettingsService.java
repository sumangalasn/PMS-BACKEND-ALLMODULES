package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.EmailSettingsRequest;
import com.example.dashboard.admin.dto.response.EmailSettingsResponse;

import java.util.List;

public interface EmailSettingsService {
    EmailSettingsResponse createSettings(EmailSettingsRequest request);
    EmailSettingsResponse updateSettings(Long id, EmailSettingsRequest request);
    EmailSettingsResponse getSettings(Long id);
    List<EmailSettingsResponse> getAllSettings();
    void deleteSettings(Long id);
}
