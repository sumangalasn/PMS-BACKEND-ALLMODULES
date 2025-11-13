package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientProjectRequest;
import com.example.dashboard.client.dto.response.ClientProjectResponse;
import com.example.dashboard.client.entity.ClientProjectStatus;
import com.example.dashboard.client.service.ClientProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/projects")
@RequiredArgsConstructor
public class ClientProjectController {

    private final ClientProjectService service;

    @PostMapping
    public ClientProjectResponse createProject(@RequestBody ClientProjectRequest request) {
        return service.createProject(request);
    }

    @GetMapping
    public List<ClientProjectResponse> getAllProjects() {
        return service.getAllProjects();
    }

    @GetMapping("/{id}")
    public ClientProjectResponse getProjectById(@PathVariable Long id) {
        return service.getProjectById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientProjectResponse> getProjectsByClient(@PathVariable String clientName) {
        return service.getProjectsByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientProjectResponse> getProjectsByStatus(@PathVariable ClientProjectStatus status) {
        return service.getProjectsByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientProjectResponse updateProject(@PathVariable Long id, @RequestBody ClientProjectRequest request) {
        return service.updateProject(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
        return "Client project deleted successfully!";
    }
}
