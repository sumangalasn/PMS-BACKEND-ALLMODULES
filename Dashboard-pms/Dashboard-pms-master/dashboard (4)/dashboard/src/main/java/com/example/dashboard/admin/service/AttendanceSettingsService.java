package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.AttendanceSettingsRequest;
import com.example.dashboard.admin.dto.response.AttendanceSettingsResponse;
import com.example.dashboard.admin.entity.AttendanceSettings;
import com.example.dashboard.admin.repository.AttendanceSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceSettingsService {

    private final AttendanceSettingsRepository repository;

    // ✅ CREATE
    public AttendanceSettingsResponse createSettings(AttendanceSettingsRequest request) {
        AttendanceSettings settings = AttendanceSettings.builder()
                .officeStartTime(request.getOfficeStartTime())
                .officeEndTime(request.getOfficeEndTime())
                .lateMarkAfterMinutes(request.getLateMarkAfterMinutes())
                .allowSelfClock(request.getAllowSelfClock())
                .monday(request.getMonday())
                .tuesday(request.getTuesday())
                .wednesday(request.getWednesday())
                .thursday(request.getThursday())
                .friday(request.getFriday())
                .saturday(request.getSaturday())
                .sunday(request.getSunday())
                .build();

        repository.save(settings);
        return mapToResponse(settings);
    }

    // ✅ UPDATE
    public AttendanceSettingsResponse updateSettings(Long id, AttendanceSettingsRequest request) {
        AttendanceSettings settings = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance settings not found with id: " + id));

        settings.setOfficeStartTime(request.getOfficeStartTime());
        settings.setOfficeEndTime(request.getOfficeEndTime());
        settings.setLateMarkAfterMinutes(request.getLateMarkAfterMinutes());
        settings.setAllowSelfClock(request.getAllowSelfClock());
        settings.setMonday(request.getMonday());
        settings.setTuesday(request.getTuesday());
        settings.setWednesday(request.getWednesday());
        settings.setThursday(request.getThursday());
        settings.setFriday(request.getFriday());
        settings.setSaturday(request.getSaturday());
        settings.setSunday(request.getSunday());

        repository.save(settings);
        return mapToResponse(settings);
    }

    // ✅ GET BY ID
    public AttendanceSettingsResponse getSettings(Long id) {
        AttendanceSettings settings = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance settings not found with id: " + id));
        return mapToResponse(settings);
    }

    // ✅ GET ALL
    public List<AttendanceSettingsResponse> getAllSettings() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void deleteSettings(Long id) {
        repository.deleteById(id);
    }

    // ✅ ENTITY → DTO Mapper
    private AttendanceSettingsResponse mapToResponse(AttendanceSettings settings) {
        return AttendanceSettingsResponse.builder()
                .id(settings.getId())
                .officeStartTime(settings.getOfficeStartTime())
                .officeEndTime(settings.getOfficeEndTime())
                .lateMarkAfterMinutes(settings.getLateMarkAfterMinutes())
                .allowSelfClock(settings.getAllowSelfClock())
                .monday(settings.getMonday())
                .tuesday(settings.getTuesday())
                .wednesday(settings.getWednesday())
                .thursday(settings.getThursday())
                .friday(settings.getFriday())
                .saturday(settings.getSaturday())
                .sunday(settings.getSunday())
                .build();
    }
}
