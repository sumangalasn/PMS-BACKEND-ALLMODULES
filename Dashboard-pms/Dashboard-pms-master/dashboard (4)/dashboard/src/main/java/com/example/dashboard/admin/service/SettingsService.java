package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.SettingsRequest;
import com.example.dashboard.admin.dto.response.SettingsResponse;
import com.example.dashboard.admin.entity.Settings;
import com.example.dashboard.admin.repository.SettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SettingsService {

    private final SettingsRepository repository;

    private static final String UPLOAD_DIR = "uploads/settings/";

    private String saveFile(MultipartFile file) {
        if (file == null || file.isEmpty()) return null;
        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath);
            return filename;
        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    public SettingsResponse create(SettingsRequest request) {
        Settings settings = Settings.builder()
                .companyName(request.getCompanyName())
                .companyEmail(request.getCompanyEmail())
                .companyPhone(request.getCompanyPhone())
                .companyWebsite(request.getCompanyWebsite())
                .companyAddress(request.getCompanyAddress())
                .defaultCurrency(request.getDefaultCurrency())
                .defaultTimezone(request.getDefaultTimezone())
                .companyLogo(saveFile(request.getCompanyLogo()))
                .adminName(request.getAdminName())
                .adminEmail(request.getAdminEmail())
                .adminPassword(request.getAdminPassword()) // ideally encode
                .adminMobile(request.getAdminMobile())
                .adminAddress(request.getAdminAddress())
                .profilePicture(saveFile(request.getProfilePicture()))
                .build();

        repository.save(settings);
        return mapToResponse(settings);
    }

    public List<SettingsResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SettingsResponse getById(Long id) {
        Settings settings = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Settings not found with id " + id));
        return mapToResponse(settings);
    }

    public SettingsResponse update(Long id, SettingsRequest request) {
        Settings settings = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Settings not found with id " + id));

        settings.setCompanyName(request.getCompanyName());
        settings.setCompanyEmail(request.getCompanyEmail());
        settings.setCompanyPhone(request.getCompanyPhone());
        settings.setCompanyWebsite(request.getCompanyWebsite());
        settings.setCompanyAddress(request.getCompanyAddress());
        settings.setDefaultCurrency(request.getDefaultCurrency());
        settings.setDefaultTimezone(request.getDefaultTimezone());

        if (request.getCompanyLogo() != null && !request.getCompanyLogo().isEmpty()) {
            settings.setCompanyLogo(saveFile(request.getCompanyLogo()));
        }

        settings.setAdminName(request.getAdminName());
        settings.setAdminEmail(request.getAdminEmail());
        if (request.getAdminPassword() != null && !request.getAdminPassword().isBlank()) {
            settings.setAdminPassword(request.getAdminPassword());
        }
        settings.setAdminMobile(request.getAdminMobile());
        settings.setAdminAddress(request.getAdminAddress());

        if (request.getProfilePicture() != null && !request.getProfilePicture().isEmpty()) {
            settings.setProfilePicture(saveFile(request.getProfilePicture()));
        }

        repository.save(settings);
        return mapToResponse(settings);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Settings not found with id " + id);
        }
        repository.deleteById(id);
    }

    private SettingsResponse mapToResponse(Settings settings) {
        return SettingsResponse.builder()
                .id(settings.getId())
                .companyName(settings.getCompanyName())
                .companyEmail(settings.getCompanyEmail())
                .companyPhone(settings.getCompanyPhone())
                .companyWebsite(settings.getCompanyWebsite())
                .companyAddress(settings.getCompanyAddress())
                .defaultCurrency(settings.getDefaultCurrency())
                .defaultTimezone(settings.getDefaultTimezone())
                .companyLogo(settings.getCompanyLogo())
                .adminName(settings.getAdminName())
                .adminEmail(settings.getAdminEmail())
                .adminMobile(settings.getAdminMobile())
                .adminAddress(settings.getAdminAddress())
                .profilePicture(settings.getProfilePicture())
                .build();
    }
}
