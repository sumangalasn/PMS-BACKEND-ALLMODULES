package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeDashboardRequest;
import com.example.dashboard.employee.dto.response.EmployeeDashboardResponse;
import com.example.dashboard.employee.entity.EmployeeDashboard;
import com.example.dashboard.employee.repository.EmployeeDashboardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeDashboardService {

    private final EmployeeDashboardRepository repository;

    // ✅ CREATE
    public EmployeeDashboardResponse create(EmployeeDashboardRequest request) {
        EmployeeDashboard dashboard = EmployeeDashboard.builder()
                .employeeName(request.getEmployeeName())
                .email(request.getEmail())
                .role(request.getRole())
                .totalProjects(request.getTotalProjects())
                .totalHoursLogged(request.getTotalHoursLogged())
                .totalPendingTasks(request.getTotalPendingTasks())
                .totalCompletedTasks(request.getTotalCompletedTasks())
                .workingFrom(request.getWorkingFrom())
                .clockInIp(request.getClockInIp())
                .clockInTime(request.getClockInTime())
                .clockOutTime(request.getClockOutTime())
                .overdueTaskTitle(request.getOverdueTaskTitle())
                .overdueTaskDueDate(request.getOverdueTaskDueDate())
                .projectActivity(request.getProjectActivity())
                .userActivity(request.getUserActivity())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        repository.save(dashboard);
        return mapToResponse(dashboard);
    }

    // ✅ UPDATE
    public EmployeeDashboardResponse update(Long id, EmployeeDashboardRequest request) {
        EmployeeDashboard dashboard = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dashboard not found"));

        dashboard.setEmployeeName(request.getEmployeeName());
        dashboard.setEmail(request.getEmail());
        dashboard.setRole(request.getRole());
        dashboard.setTotalProjects(request.getTotalProjects());
        dashboard.setTotalHoursLogged(request.getTotalHoursLogged());
        dashboard.setTotalPendingTasks(request.getTotalPendingTasks());
        dashboard.setTotalCompletedTasks(request.getTotalCompletedTasks());
        dashboard.setWorkingFrom(request.getWorkingFrom());
        dashboard.setClockInIp(request.getClockInIp());
        dashboard.setClockInTime(request.getClockInTime());
        dashboard.setClockOutTime(request.getClockOutTime());
        dashboard.setOverdueTaskTitle(request.getOverdueTaskTitle());
        dashboard.setOverdueTaskDueDate(request.getOverdueTaskDueDate());
        dashboard.setProjectActivity(request.getProjectActivity());
        dashboard.setUserActivity(request.getUserActivity());
        dashboard.setUpdatedAt(LocalDateTime.now());

        repository.save(dashboard);
        return mapToResponse(dashboard);
    }

    // ✅ GET BY ID
    public EmployeeDashboardResponse getById(Long id) {
        return repository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Dashboard not found"));
    }

    // ✅ GET ALL
    public List<EmployeeDashboardResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // ✅ Mapper
    private EmployeeDashboardResponse mapToResponse(EmployeeDashboard entity) {
        return EmployeeDashboardResponse.builder()
                .id(entity.getId())
                .employeeName(entity.getEmployeeName())
                .role(entity.getRole())
                .totalProjects(entity.getTotalProjects())
                .totalHoursLogged(entity.getTotalHoursLogged())
                .totalPendingTasks(entity.getTotalPendingTasks())
                .totalCompletedTasks(entity.getTotalCompletedTasks())
                .workingFrom(entity.getWorkingFrom())
                .clockInTime(entity.getClockInTime())
                .clockOutTime(entity.getClockOutTime())
                .overdueTaskTitle(entity.getOverdueTaskTitle())
                .overdueTaskDueDate(entity.getOverdueTaskDueDate())
                .projectActivity(entity.getProjectActivity())
                .userActivity(entity.getUserActivity())
                .build();
    }
}
