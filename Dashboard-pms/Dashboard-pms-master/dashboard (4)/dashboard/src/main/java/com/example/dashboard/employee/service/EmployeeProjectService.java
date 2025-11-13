package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeProjectRequest;
import com.example.dashboard.employee.dto.response.EmployeeProjectResponse;
import com.example.dashboard.employee.entity.EmployeeProject;
import com.example.dashboard.employee.entity.EmployeeProjectStatus;
import com.example.dashboard.employee.repository.EmployeeProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeProjectService {

    private final EmployeeProjectRepository repository;

    // ✅ Create project
    public EmployeeProjectResponse createProject(EmployeeProjectRequest request) {
        EmployeeProject project = EmployeeProject.builder()
                .projectName(request.getProjectName())
                .projectMembers(request.getProjectMembers())
                .deadline(request.getDeadline())
                .completedPercentage(request.getCompletedPercentage())
                .clientName(request.getClientName())
                .status(request.getStatus() != null ? request.getStatus() : EmployeeProjectStatus.NOT_STARTED)
                .build();

        EmployeeProject saved = repository.save(project);
        return toResponse(saved);
    }

    // ✅ Get all projects
    public List<EmployeeProjectResponse> getAllProjects() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get project by ID
    public EmployeeProjectResponse getProjectById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
    }

    // ✅ Update project
    public EmployeeProjectResponse updateProject(Long id, EmployeeProjectRequest request) {
        EmployeeProject project = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));

        project.setProjectName(request.getProjectName());
        project.setProjectMembers(request.getProjectMembers());
        project.setDeadline(request.getDeadline());
        project.setCompletedPercentage(request.getCompletedPercentage());
        project.setClientName(request.getClientName());
        project.setStatus(request.getStatus());

        EmployeeProject updated = repository.save(project);
        return toResponse(updated);
    }

    // ✅ Delete project
    public void deleteProject(Long id) {
        repository.deleteById(id);
    }

    // ✅ Get projects by client
    public List<EmployeeProjectResponse> getProjectsByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Convert entity → response
    private EmployeeProjectResponse toResponse(EmployeeProject project) {
        return EmployeeProjectResponse.builder()
                .id(project.getId())
                .projectName(project.getProjectName())
                .projectMembers(project.getProjectMembers())
                .deadline(project.getDeadline())
                .completedPercentage(project.getCompletedPercentage())
                .clientName(project.getClientName())
                .status(project.getStatus())
                .build();
    }
}
