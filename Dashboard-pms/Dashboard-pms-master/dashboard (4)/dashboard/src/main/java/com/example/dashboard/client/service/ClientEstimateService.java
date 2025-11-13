package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientEstimateRequest;
import com.example.dashboard.client.dto.response.ClientEstimateResponse;
import com.example.dashboard.client.entity.ClientEstimate;
import com.example.dashboard.client.entity.ClientEstimateStatus;
import com.example.dashboard.client.repository.ClientEstimateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientEstimateService {

    private final ClientEstimateRepository repository;

    // ✅ Create new estimate
    public ClientEstimateResponse createEstimate(ClientEstimateRequest request) {
        ClientEstimate estimate = ClientEstimate.builder()
                .totalAmount(request.getTotalAmount())
                .validTill(request.getValidTill())
                .status(request.getStatus() != null ? request.getStatus() : ClientEstimateStatus.WAITING)
                .clientName(request.getClientName())
                .projectName(request.getProjectName())
                .build();

        ClientEstimate saved = repository.save(estimate);
        return toResponse(saved);
    }

    // ✅ Get all estimates
    public List<ClientEstimateResponse> getAllEstimates() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get estimate by ID
    public ClientEstimateResponse getEstimateById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Estimate not found with ID: " + id));
    }

    // ✅ Get estimates by client
    public List<ClientEstimateResponse> getEstimatesByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get estimates by status
    public List<ClientEstimateResponse> getEstimatesByStatus(ClientEstimateStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update estimate
    public ClientEstimateResponse updateEstimate(Long id, ClientEstimateRequest request) {
        ClientEstimate existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estimate not found with ID: " + id));

        existing.setTotalAmount(request.getTotalAmount());
        existing.setValidTill(request.getValidTill());
        existing.setStatus(request.getStatus());
        existing.setClientName(request.getClientName());
        existing.setProjectName(request.getProjectName());

        ClientEstimate updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete estimate
    public void deleteEstimate(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert Entity → Response DTO
    private ClientEstimateResponse toResponse(ClientEstimate estimate) {
        return ClientEstimateResponse.builder()
                .id(estimate.getId())
                .totalAmount(estimate.getTotalAmount())
                .validTill(estimate.getValidTill())
                .status(estimate.getStatus())
                .clientName(estimate.getClientName())
                .projectName(estimate.getProjectName())
                .build();
    }
}
