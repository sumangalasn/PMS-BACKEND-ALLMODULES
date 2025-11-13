package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientStickyNoteRequest;
import com.example.dashboard.client.dto.response.ClientStickyNoteResponse;
import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import com.example.dashboard.client.service.ClientStickyNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/stickynotes")
@RequiredArgsConstructor
public class ClientStickyNoteController {

    private final ClientStickyNoteService service;

    @PostMapping
    public ClientStickyNoteResponse createStickyNote(@RequestBody ClientStickyNoteRequest request) {
        return service.createStickyNote(request);
    }

    @GetMapping
    public List<ClientStickyNoteResponse> getAllStickyNotes() {
        return service.getAllStickyNotes();
    }

    @GetMapping("/{id}")
    public ClientStickyNoteResponse getStickyNoteById(@PathVariable Long id) {
        return service.getStickyNoteById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientStickyNoteResponse> getStickyNotesByClient(@PathVariable String clientName) {
        return service.getStickyNotesByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientStickyNoteResponse> getStickyNotesByStatus(@PathVariable ClientStickyNoteStatus status) {
        return service.getStickyNotesByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientStickyNoteResponse updateStickyNote(@PathVariable Long id, @RequestBody ClientStickyNoteRequest request) {
        return service.updateStickyNote(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteStickyNote(@PathVariable Long id) {
        service.deleteStickyNote(id);
        return "Sticky note deleted successfully!";
    }
}
