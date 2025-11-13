package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeStickyNoteRequest;
import com.example.dashboard.employee.dto.response.EmployeeStickyNoteResponse;
import com.example.dashboard.employee.entity.EmployeeStickyNote;
import com.example.dashboard.employee.entity.EmployeeStickyNoteStatus;
import com.example.dashboard.employee.repository.EmployeeStickyNoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeStickyNoteService {

    private final EmployeeStickyNoteRepository repository;

    // ✅ Create sticky note
    public EmployeeStickyNoteResponse createStickyNote(EmployeeStickyNoteRequest request) {
        EmployeeStickyNote note = EmployeeStickyNote.builder()
                .employeeId(request.getEmployeeId())
                .title(request.getTitle())
                .content(request.getContent())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .status(request.getStatus() != null ? request.getStatus() : EmployeeStickyNoteStatus.ACTIVE)
                .build();

        EmployeeStickyNote saved = repository.save(note);
        return toResponse(saved);
    }

    // ✅ Get all sticky notes
    public List<EmployeeStickyNoteResponse> getAllStickyNotes() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get sticky notes by employee
    public List<EmployeeStickyNoteResponse> getNotesByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get sticky notes by status
    public List<EmployeeStickyNoteResponse> getNotesByStatus(EmployeeStickyNoteStatus status) {
        return repository.findByStatus(status).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get sticky note by ID
    public EmployeeStickyNoteResponse getNoteById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Sticky Note not found with ID: " + id));
    }

    // ✅ Update sticky note
    public EmployeeStickyNoteResponse updateStickyNote(Long id, EmployeeStickyNoteRequest request) {
        EmployeeStickyNote existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sticky Note not found with ID: " + id));

        existing.setTitle(request.getTitle());
        existing.setContent(request.getContent());
        existing.setUpdatedAt(LocalDateTime.now());
        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }

        EmployeeStickyNote updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete sticky note
    public void deleteStickyNote(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert entity to response
    private EmployeeStickyNoteResponse toResponse(EmployeeStickyNote note) {
        return EmployeeStickyNoteResponse.builder()
                .id(note.getId())
                .employeeId(note.getEmployeeId())
                .title(note.getTitle())
                .content(note.getContent())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .status(note.getStatus())
                .build();
    }
}
