package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.TicketAgentRequest;
import com.example.dashboard.admin.dto.response.TicketAgentResponse;
import com.example.dashboard.admin.service.TicketAgentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/ticket-agents")
@RequiredArgsConstructor
public class TicketAgentController {

    private final TicketAgentService service;
    @PostMapping
    public ResponseEntity<TicketAgentResponse> createAgent(@RequestBody TicketAgentRequest request) {
        return ResponseEntity.ok(service.createAgent(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TicketAgentResponse> updateAgent(@PathVariable Long id, @RequestBody TicketAgentRequest request) {
        return ResponseEntity.ok(service.updateAgent(id, request));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TicketAgentResponse> getAgent(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAgent(id));
    }

    @GetMapping
    public ResponseEntity<List<TicketAgentResponse>> getAllAgents() {
        return ResponseEntity.ok(service.getAllAgents());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable Long id) {
        service.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }
}
