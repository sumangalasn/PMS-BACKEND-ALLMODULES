package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientIssueRequest;
import com.example.dashboard.client.dto.response.ClientIssueResponse;
import com.example.dashboard.client.entity.ClientIssue;
import com.example.dashboard.client.entity.ClientIssueStatus;
import com.example.dashboard.client.repository.ClientIssueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientIssueService {

    private final ClientIssueRepository repository;

    // ✅ Create new issue
    public ClientIssueResponse createIssue(ClientIssueRequest request) {
        ClientIssue issue = ClientIssue.builder()
                .projectName(request.getProjectName())
                .issueDescription(request.getIssueDescription())
                .status(request.getStatus() != null ? request.getStatus() : ClientIssueStatus.PENDING)
                .createdOn(LocalDate.now())
                .clientName(request.getClientName())
                .build();

        ClientIssue saved = repository.save(issue);
        return toResponse(saved);
    }

    // ✅ Get all issues
    public List<ClientIssueResponse> getAllIssues() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get issue by ID
    public ClientIssueResponse getIssueById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Issue not found with ID: " + id));
    }

    // ✅ Get issues by client name
    public List<ClientIssueResponse> getIssuesByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get issues by status
    public List<ClientIssueResponse> getIssuesByStatus(ClientIssueStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update issue
    public ClientIssueResponse updateIssue(Long id, ClientIssueRequest request) {
        ClientIssue existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found with ID: " + id));

        existing.setProjectName(request.getProjectName());
        existing.setIssueDescription(request.getIssueDescription());
        existing.setStatus(request.getStatus());
        existing.setClientName(request.getClientName());

        ClientIssue updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete issue
    public void deleteIssue(Long id) {
        repository.deleteById(id);
    }

    // ✅ Helper method: Entity → Response DTO
    private ClientIssueResponse toResponse(ClientIssue issue) {
        return ClientIssueResponse.builder()
                .id(issue.getId())
                .projectName(issue.getProjectName())
                .issueDescription(issue.getIssueDescription())
                .status(issue.getStatus())
                .createdOn(issue.getCreatedOn())
                .clientName(issue.getClientName())
                .build();
    }
}
