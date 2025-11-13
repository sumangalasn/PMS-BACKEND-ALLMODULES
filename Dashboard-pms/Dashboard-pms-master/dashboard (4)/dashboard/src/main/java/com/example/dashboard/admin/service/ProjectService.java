package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.ProjectRequest;
import com.example.dashboard.admin.dto.response.ProjectResponse;
import com.example.dashboard.admin.entity.Project;
import com.example.dashboard.admin.entity.ProjectStatus;
import com.example.dashboard.admin.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectResponse createProject(ProjectRequest request) {
        Project project = Project.builder()
                .projectName(request.getProjectName())
                .projectMembers(request.getProjectMembers())
                .deadline(request.getDeadline())
                .clientName(request.getClientName())
                .status(request.getStatus() != null ? request.getStatus() : ProjectStatus.IN_PROGRESS)
                .completionPercentage(request.getCompletionPercentage() != null ? request.getCompletionPercentage() : 0)
                .description(request.getDescription())
                .build();

        projectRepository.save(project);
        return mapToResponse(project);
    }

    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProjectResponse getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
        return mapToResponse(project);
    }

    public List<ProjectResponse> getProjectsByStatus(String status) {
        ProjectStatus projectStatus = ProjectStatus.valueOf(status.toUpperCase());
        return projectRepository.findByStatus(projectStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));

        project.setProjectName(request.getProjectName());
        project.setProjectMembers(request.getProjectMembers());
        project.setDeadline(request.getDeadline());
        project.setClientName(request.getClientName());
        project.setStatus(request.getStatus());
        project.setCompletionPercentage(request.getCompletionPercentage());
        project.setDescription(request.getDescription());

        projectRepository.save(project);
        return mapToResponse(project);
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    private ProjectResponse mapToResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .projectName(project.getProjectName())
                .projectMembers(project.getProjectMembers())
                .deadline(project.getDeadline())
                .clientName(project.getClientName())
                .status(project.getStatus())
                .completionPercentage(project.getCompletionPercentage())
                .description(project.getDescription())
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }
}
