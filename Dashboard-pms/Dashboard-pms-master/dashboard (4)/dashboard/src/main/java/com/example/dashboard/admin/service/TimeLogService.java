package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TimeLogRequest;
import com.example.dashboard.admin.dto.response.TimeLogResponse;
import com.example.dashboard.admin.entity.TimeLog;
import com.example.dashboard.admin.repository.TimeLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimeLogService {

    private final TimeLogRepository timeLogRepository;

    // ✅ CREATE
    public TimeLogResponse createTimeLog(TimeLogRequest request) {
        validateRequest(request);

        double totalHours = calculateTotalHours(request.getStartTime(), request.getEndTime());

        TimeLog log = TimeLog.builder()
                .projectName(request.getProjectName().trim())
                .employeeName(request.getEmployeeName().trim())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .totalHours(totalHours)
                .memo(request.getMemo().trim())
                .build();

        TimeLog saved = timeLogRepository.save(log);
        return mapToResponse(saved);
    }

    // ✅ READ ALL
    public List<TimeLogResponse> getAllTimeLogs() {
        return timeLogRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ READ BY ID
    public TimeLogResponse getTimeLogById(Long id) {
        TimeLog log = timeLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Time log not found with ID: " + id));
        return mapToResponse(log);
    }

    // ✅ READ BY PROJECT NAME
    public List<TimeLogResponse> getTimeLogsByProject(String projectName) {
        return timeLogRepository.findByProjectName(projectName.trim())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ READ BY EMPLOYEE NAME
    public List<TimeLogResponse> getTimeLogsByEmployee(String employeeName) {
        return timeLogRepository.findByEmployeeName(employeeName.trim())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ UPDATE
    public TimeLogResponse updateTimeLog(Long id, TimeLogRequest request) {
        validateRequest(request);

        TimeLog existing = timeLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Time log not found with ID: " + id));

        double totalHours = calculateTotalHours(request.getStartTime(), request.getEndTime());

        existing.setProjectName(request.getProjectName().trim());
        existing.setEmployeeName(request.getEmployeeName().trim());
        existing.setStartTime(request.getStartTime());
        existing.setEndTime(request.getEndTime());
        existing.setTotalHours(totalHours);
        existing.setMemo(request.getMemo().trim());

        TimeLog updated = timeLogRepository.save(existing);
        return mapToResponse(updated);
    }

    // ✅ DELETE
    public void deleteTimeLog(Long id) {
        if (!timeLogRepository.existsById(id)) {
            throw new RuntimeException("Time log not found with ID: " + id);
        }
        timeLogRepository.deleteById(id);
    }

    // 🧩 Helper — Map Entity → DTO
    private TimeLogResponse mapToResponse(TimeLog log) {
        return TimeLogResponse.builder()
                .id(log.getId())
                .projectName(log.getProjectName())
                .employeeName(log.getEmployeeName())
                .startTime(log.getStartTime())
                .endTime(log.getEndTime())
                .totalHours(log.getTotalHours())
                .memo(log.getMemo())
                .createdAt(log.getCreatedAt())
                .build();
    }

    // 🧮 Helper — Calculate total hours between two timestamps
    private double calculateTotalHours(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null)
            throw new IllegalArgumentException("Start and end times cannot be null");
        if (end.isBefore(start))
            throw new IllegalArgumentException("End time cannot be before start time");
        return Duration.between(start, end).toMinutes() / 60.0;
    }

    // ✅ Helper — Validate input
    private void validateRequest(TimeLogRequest request) {
        if (request.getProjectName() == null || request.getProjectName().isBlank()) {
            throw new IllegalArgumentException("Project name cannot be null or blank");
        }
        if (request.getEmployeeName() == null || request.getEmployeeName().isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be null or blank");
        }
        if (request.getStartTime() == null || request.getEndTime() == null) {
            throw new IllegalArgumentException("Start and end times cannot be null");
        }
        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (request.getMemo() == null || request.getMemo().isBlank()) {
            throw new IllegalArgumentException("Memo cannot be blank");
        }
    }
}
