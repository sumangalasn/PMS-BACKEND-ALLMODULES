package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientIssueRequest;
import com.example.dashboard.client.dto.response.ClientIssueResponse;
import com.example.dashboard.client.entity.ClientIssueStatus;
import com.example.dashboard.client.service.ClientIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/issues")
@RequiredArgsConstructor
public class ClientIssueController {

    private final ClientIssueService service;

    @PostMapping
    public ClientIssueResponse createIssue(@RequestBody ClientIssueRequest request) {
        return service.createIssue(request);
    }

    @GetMapping
    public List<ClientIssueResponse> getAllIssues() {
        return service.getAllIssues();
    }

    @GetMapping("/{id}")
    public ClientIssueResponse getIssueById(@PathVariable Long id) {
        return service.getIssueById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientIssueResponse> getIssuesByClient(@PathVariable String clientName) {
        return service.getIssuesByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientIssueResponse> getIssuesByStatus(@PathVariable ClientIssueStatus status) {
        return service.getIssuesByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientIssueResponse updateIssue(@PathVariable Long id, @RequestBody ClientIssueRequest request) {
        return service.updateIssue(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteIssue(@PathVariable Long id) {
        service.deleteIssue(id);
        return "Client issue deleted successfully!";
    }
}
