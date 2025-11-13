package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientDashboardRequest;
import com.example.dashboard.client.dto.response.ClientDashboardResponse;
import com.example.dashboard.client.service.ClientDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/dashboard")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ClientDashboardController {

    private final ClientDashboardService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<ClientDashboardResponse> create(@RequestBody ClientDashboardRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ClientDashboardResponse> update(@PathVariable Long id,
                                                          @RequestBody ClientDashboardRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ClientDashboardResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<ClientDashboardResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
