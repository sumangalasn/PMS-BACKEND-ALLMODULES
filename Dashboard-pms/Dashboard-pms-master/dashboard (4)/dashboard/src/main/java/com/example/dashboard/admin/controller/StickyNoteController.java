package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.StickyNoteRequest;
import com.example.dashboard.admin.dto.response.StickyNoteResponse;
import com.example.dashboard.admin.service.StickyNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/sticky-notes")
@RequiredArgsConstructor
public class StickyNoteController {

    private final StickyNoteService stickyNoteService;

    @PostMapping
    public ResponseEntity<StickyNoteResponse> createSticky(@RequestBody StickyNoteRequest request) {
        return ResponseEntity.ok(stickyNoteService.createSticky(request));
    }
    @GetMapping
    public ResponseEntity<List<StickyNoteResponse>> getAllStickyNotes() {
        return ResponseEntity.ok(stickyNoteService.getAllStickyNotes());
    }
    @GetMapping("/user/{createdBy}")
    public ResponseEntity<List<StickyNoteResponse>> getNotesByUser(@PathVariable String createdBy) {
        return ResponseEntity.ok(stickyNoteService.getNotesByUser(createdBy));
    }
    @GetMapping("/{id}")
    public ResponseEntity<StickyNoteResponse> getStickyById(@PathVariable Long id) {
        return ResponseEntity.ok(stickyNoteService.getStickyById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StickyNoteResponse> updateSticky(@PathVariable Long id,
                                                           @RequestBody StickyNoteRequest request) {
        return ResponseEntity.ok(stickyNoteService.updateSticky(id, request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSticky(@PathVariable Long id) {
        stickyNoteService.deleteSticky(id);
        return ResponseEntity.ok("Sticky Note deleted successfully");
    }
}
