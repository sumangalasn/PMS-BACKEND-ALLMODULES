package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientStickyNoteRequest;
import com.example.dashboard.client.dto.response.ClientStickyNoteResponse;
import com.example.dashboard.client.entity.ClientStickyNote;
import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import com.example.dashboard.client.repository.ClientStickyNoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientStickyNoteService {

    private final ClientStickyNoteRepository repository;

    public ClientStickyNoteResponse createStickyNote(ClientStickyNoteRequest request) {
        ClientStickyNote note = ClientStickyNote.builder()
                .noteTitle(request.getNoteTitle())
                .noteContent(request.getNoteContent())
                .status(request.getStatus() != null ? request.getStatus() : ClientStickyNoteStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .lastUpdated(LocalDateTime.now())
                .clientName(request.getClientName())
                .build();

        ClientStickyNote saved = repository.save(note);
        return toResponse(saved);
    }

    public List<ClientStickyNoteResponse> getAllStickyNotes() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ClientStickyNoteResponse getStickyNoteById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Sticky note not found with ID: " + id));
    }
    public List<ClientStickyNoteResponse> getStickyNotesByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<ClientStickyNoteResponse> getStickyNotesByStatus(ClientStickyNoteStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ClientStickyNoteResponse updateStickyNote(Long id, ClientStickyNoteRequest request) {
        ClientStickyNote existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sticky note not found with ID: " + id));

        existing.setNoteTitle(request.getNoteTitle());
        existing.setNoteContent(request.getNoteContent());
        existing.setStatus(request.getStatus());
        existing.setLastUpdated(LocalDateTime.now());
        existing.setClientName(request.getClientName());

        ClientStickyNote updated = repository.save(existing);
        return toResponse(updated);
    }
    public void deleteStickyNote(Long id) {
        repository.deleteById(id);
    }
    private ClientStickyNoteResponse toResponse(ClientStickyNote note) {
        return ClientStickyNoteResponse.builder()
                .id(note.getId())
                .noteTitle(note.getNoteTitle())
                .noteContent(note.getNoteContent())
                .createdAt(note.getCreatedAt())
                .lastUpdated(note.getLastUpdated())
                .status(note.getStatus())
                .clientName(note.getClientName())
                .build();
    }
}
