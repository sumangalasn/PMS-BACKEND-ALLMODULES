package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientDashboardRequest;
import com.example.dashboard.client.dto.response.ClientDashboardResponse;
import com.example.dashboard.client.entity.ClientDashboard;
import com.example.dashboard.client.repository.ClientDashboardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientDashboardService {

    private final ClientDashboardRepository repository;

    // ✅ CREATE
    public ClientDashboardResponse create(ClientDashboardRequest request) {
        ClientDashboard dashboard = ClientDashboard.builder()
                .clientName(request.getClientName())
                .totalProjects(request.getTotalProjects())
                .pendingIssues(request.getPendingIssues())
                .totalPaidAmount(request.getTotalPaidAmount())
                .totalOutstandingPayment(request.getTotalOutstandingPayment())
                .pendingIssuesDescription(request.getPendingIssuesDescription())
                .projectActivityTimeline(request.getProjectActivityTimeline())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        repository.save(dashboard);
        return mapToResponse(dashboard);
    }

    // ✅ UPDATE
    public ClientDashboardResponse update(Long id, ClientDashboardRequest request) {
        ClientDashboard dashboard = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client Dashboard not found"));

        dashboard.setClientName(request.getClientName());
        dashboard.setTotalProjects(request.getTotalProjects());
        dashboard.setPendingIssues(request.getPendingIssues());
        dashboard.setTotalPaidAmount(request.getTotalPaidAmount());
        dashboard.setTotalOutstandingPayment(request.getTotalOutstandingPayment());
        dashboard.setPendingIssuesDescription(request.getPendingIssuesDescription());
        dashboard.setProjectActivityTimeline(request.getProjectActivityTimeline());
        dashboard.setUpdatedAt(LocalDateTime.now());

        repository.save(dashboard);
        return mapToResponse(dashboard);
    }

    // ✅ GET BY ID
    public ClientDashboardResponse getById(Long id) {
        return repository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Client Dashboard not found"));
    }

    // ✅ GET ALL
    public List<ClientDashboardResponse> getAll() {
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
    private ClientDashboardResponse mapToResponse(ClientDashboard entity) {
        return ClientDashboardResponse.builder()
                .id(entity.getId())
                .clientName(entity.getClientName())
                .totalProjects(entity.getTotalProjects())
                .pendingIssues(entity.getPendingIssues())
                .totalPaidAmount(entity.getTotalPaidAmount())
                .totalOutstandingPayment(entity.getTotalOutstandingPayment())
                .pendingIssuesDescription(entity.getPendingIssuesDescription())
                .projectActivityTimeline(entity.getProjectActivityTimeline())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
