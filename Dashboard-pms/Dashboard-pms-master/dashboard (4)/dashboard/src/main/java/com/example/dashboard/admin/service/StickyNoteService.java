package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.StickyNoteRequest;
import com.example.dashboard.admin.dto.response.StickyNoteResponse;
import com.example.dashboard.admin.entity.StickyNote;
import com.example.dashboard.admin.entity.NoteStatus;
import com.example.dashboard.admin.repository.StickyNoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StickyNoteService {

    private final StickyNoteRepository stickyNoteRepository;

    public StickyNoteResponse createSticky(StickyNoteRequest request) {
        StickyNote stickyNote = StickyNote.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .color(request.getColor())
                .createdBy(request.getCreatedBy())
                .priority(request.getPriority())
                .status(request.getStatus() != null ? request.getStatus() : NoteStatus.ACTIVE)
                .build();

        stickyNoteRepository.save(stickyNote);
        return mapToResponse(stickyNote);
    }

    public List<StickyNoteResponse> getAllStickyNotes() {
        return stickyNoteRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<StickyNoteResponse> getNotesByUser(String createdBy) {
        return stickyNoteRepository.findByCreatedBy(createdBy)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public StickyNoteResponse getStickyById(Long id) {
        StickyNote note = stickyNoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sticky Note not found with ID: " + id));
        return mapToResponse(note);
    }

    public StickyNoteResponse updateSticky(Long id, StickyNoteRequest request) {
        StickyNote note = stickyNoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sticky Note not found with ID: " + id));

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setColor(request.getColor());
        note.setCreatedBy(request.getCreatedBy());
        note.setPriority(request.getPriority());
        note.setStatus(request.getStatus());

        stickyNoteRepository.save(note);
        return mapToResponse(note);
    }

    public void deleteSticky(Long id) {
        stickyNoteRepository.deleteById(id);
    }

    private StickyNoteResponse mapToResponse(StickyNote note) {
        return StickyNoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .color(note.getColor())
                .createdBy(note.getCreatedBy())
                .priority(note.getPriority())
                .status(note.getStatus())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .build();
    }
}
