package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeStickyNoteRequest;
import com.example.dashboard.employee.dto.response.EmployeeStickyNoteResponse;
import com.example.dashboard.employee.entity.EmployeeStickyNoteStatus;
import com.example.dashboard.employee.service.EmployeeStickyNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/stickynotes")
@RequiredArgsConstructor
public class EmployeeStickyNoteController {

    private final EmployeeStickyNoteService service;

    @PostMapping
    public EmployeeStickyNoteResponse createStickyNote(@RequestBody EmployeeStickyNoteRequest request) {
        return service.createStickyNote(request);
    }

    @GetMapping
    public List<EmployeeStickyNoteResponse> getAllStickyNotes() {
        return service.getAllStickyNotes();
    }

    @GetMapping("/{id}")
    public EmployeeStickyNoteResponse getNoteById(@PathVariable Long id) {
        return service.getNoteById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeStickyNoteResponse> getNotesByEmployee(@PathVariable Long employeeId) {
        return service.getNotesByEmployee(employeeId);
    }

    @GetMapping("/status/{status}")
    public List<EmployeeStickyNoteResponse> getNotesByStatus(@PathVariable EmployeeStickyNoteStatus status) {
        return service.getNotesByStatus(status);
    }

    @PutMapping("/{id}")
    public EmployeeStickyNoteResponse updateStickyNote(@PathVariable Long id,
                                                       @RequestBody EmployeeStickyNoteRequest request) {
        return service.updateStickyNote(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteStickyNote(@PathVariable Long id) {
        service.deleteStickyNote(id);
        return "Sticky Note deleted successfully!";
    }
}
