package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeProjectRequest;
import com.example.dashboard.employee.dto.response.EmployeeProjectResponse;
import com.example.dashboard.employee.service.EmployeeProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/projects")
@RequiredArgsConstructor
public class EmployeeProjectController {

    private final EmployeeProjectService service;

    @PostMapping
    public EmployeeProjectResponse createProject(@RequestBody EmployeeProjectRequest request) {
        return service.createProject(request);
    }

    @GetMapping
    public List<EmployeeProjectResponse> getAllProjects() {
        return service.getAllProjects();
    }

    @GetMapping("/{id}")
    public EmployeeProjectResponse getProjectById(@PathVariable Long id) {
        return service.getProjectById(id);
    }

    @PutMapping("/{id}")
    public EmployeeProjectResponse updateProject(@PathVariable Long id,
                                                 @RequestBody EmployeeProjectRequest request) {
        return service.updateProject(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
        return "Project deleted successfully!";
    }

    @GetMapping("/client/{clientName}")
    public List<EmployeeProjectResponse> getProjectsByClient(@PathVariable String clientName) {
        return service.getProjectsByClient(clientName);
    }
}
