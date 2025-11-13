package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeNoticeRequest;
import com.example.dashboard.employee.dto.response.EmployeeNoticeResponse;
import com.example.dashboard.employee.entity.EmployeeNotice;
import com.example.dashboard.employee.entity.EmployeeNoticeStatus;
import com.example.dashboard.employee.repository.EmployeeNoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeNoticeService {

    private final EmployeeNoticeRepository repository;

    // ✅ Create a new notice
    public EmployeeNoticeResponse createNotice(EmployeeNoticeRequest request) {
        EmployeeNotice notice = EmployeeNotice.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .status(request.getStatus() != null ? request.getStatus() : EmployeeNoticeStatus.ACTIVE)
                .build();

        EmployeeNotice saved = repository.save(notice);
        return toResponse(saved);
    }

    // ✅ Get all notices
    public List<EmployeeNoticeResponse> getAllNotices() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get notice by ID
    public EmployeeNoticeResponse getNoticeById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Notice not found with ID: " + id));
    }

    // ✅ Get active notices
    public List<EmployeeNoticeResponse> getActiveNotices() {
        return repository.findByStatus(EmployeeNoticeStatus.ACTIVE)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update notice
    public EmployeeNoticeResponse updateNotice(Long id, EmployeeNoticeRequest request) {
        EmployeeNotice existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with ID: " + id));

        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setUpdatedAt(LocalDateTime.now());
        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }

        EmployeeNotice updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete notice
    public void deleteNotice(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert entity → response
    private EmployeeNoticeResponse toResponse(EmployeeNotice notice) {
        return EmployeeNoticeResponse.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .description(notice.getDescription())
                .createdAt(notice.getCreatedAt())
                .updatedAt(notice.getUpdatedAt())
                .status(notice.getStatus())
                .build();
    }
}
