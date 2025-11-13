package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.EmailSettingsRequest;
import com.example.dashboard.admin.dto.response.EmailSettingsResponse;
import com.example.dashboard.admin.entity.EmailSettings;
import com.example.dashboard.admin.repository.EmailSettingsRepository;
import com.example.dashboard.admin.service.EmailSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmailSettingsServiceImpl implements EmailSettingsService {

    private final EmailSettingsRepository repository;

    @Override
    public EmailSettingsResponse createSettings(EmailSettingsRequest request) {
        EmailSettings settings = EmailSettings.builder()
                .userRegistration(request.isUserRegistration())
                .employeeAssignToProject(request.isEmployeeAssignToProject())
                .newNoticePublished(request.isNewNoticePublished())
                .userAssignToTask(request.isUserAssignToTask())
                .build();
        repository.save(settings);
        return mapToResponse(settings);
    }

    @Override
    public EmailSettingsResponse updateSettings(Long id, EmailSettingsRequest request) {
        EmailSettings settings = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Settings not found with id: " + id));

        settings.setUserRegistration(request.isUserRegistration());
        settings.setEmployeeAssignToProject(request.isEmployeeAssignToProject());
        settings.setNewNoticePublished(request.isNewNoticePublished());
        settings.setUserAssignToTask(request.isUserAssignToTask());

        repository.save(settings);
        return mapToResponse(settings);
    }

    @Override
    public EmailSettingsResponse getSettings(Long id) {
        EmailSettings settings = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Settings not found with id: " + id));
        return mapToResponse(settings);
    }

    @Override
    public List<EmailSettingsResponse> getAllSettings() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteSettings(Long id) {
        repository.deleteById(id);
    }

    private EmailSettingsResponse mapToResponse(EmailSettings settings) {
        return EmailSettingsResponse.builder()
                .id(settings.getId())
                .userRegistration(settings.isUserRegistration())
                .employeeAssignToProject(settings.isEmployeeAssignToProject())
                .newNoticePublished(settings.isNewNoticePublished())
                .userAssignToTask(settings.isUserAssignToTask())
                .build();
    }
}
