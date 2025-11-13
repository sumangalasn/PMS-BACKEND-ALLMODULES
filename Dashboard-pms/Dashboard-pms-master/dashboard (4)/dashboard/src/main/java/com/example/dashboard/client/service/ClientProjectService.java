package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientProjectRequest;
import com.example.dashboard.client.dto.response.ClientProjectResponse;
import com.example.dashboard.client.entity.ClientProject;
import com.example.dashboard.client.entity.ClientProjectStatus;
import com.example.dashboard.client.repository.ClientProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientProjectService {

    private final ClientProjectRepository repository;

    // ✅ Create a new project
    public ClientProjectResponse createProject(ClientProjectRequest request) {
        ClientProject project = ClientProject.builder()
                .projectName(request.getProjectName())
                .members(request.getMembers())
                .deadline(request.getDeadline())
                .completionPercentage(request.getCompletionPercentage())
                .status(request.getStatus() != null ? request.getStatus() : ClientProjectStatus.NOT_STARTED)
                .clientName(request.getClientName())
                .build();

        ClientProject saved = repository.save(project);
        return toResponse(saved);
    }

    // ✅ Get all projects
    public List<ClientProjectResponse> getAllProjects() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get project by ID
    public ClientProjectResponse getProjectById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
    }

    // ✅ Get projects by client name
    public List<ClientProjectResponse> getProjectsByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get projects by status
    public List<ClientProjectResponse> getProjectsByStatus(ClientProjectStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update project
    public ClientProjectResponse updateProject(Long id, ClientProjectRequest request) {
        ClientProject existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));

        existing.setProjectName(request.getProjectName());
        existing.setMembers(request.getMembers());
        existing.setDeadline(request.getDeadline());
        existing.setCompletionPercentage(request.getCompletionPercentage());
        existing.setStatus(request.getStatus());
        existing.setClientName(request.getClientName());

        ClientProject updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete project
    public void deleteProject(Long id) {
        repository.deleteById(id);
    }

    // ✅ Helper method to convert Entity → Response DTO
    private ClientProjectResponse toResponse(ClientProject project) {
        return ClientProjectResponse.builder()
                .id(project.getId())
                .projectName(project.getProjectName())
                .members(project.getMembers())
                .deadline(project.getDeadline())
                .completionPercentage(project.getCompletionPercentage())
                .status(project.getStatus())
                .clientName(project.getClientName())
                .build();
    }
}
