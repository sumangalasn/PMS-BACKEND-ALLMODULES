package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.EstimateRequest;
import com.example.dashboard.admin.dto.response.EstimateResponse;
import com.example.dashboard.admin.entity.Estimate;
import com.example.dashboard.admin.entity.EstimateStatus;
import com.example.dashboard.admin.repository.EstimateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EstimateService {

    private final EstimateRepository estimateRepository;

    // ✅ Create Estimate
    public EstimateResponse createEstimate(EstimateRequest request) {
        Estimate estimate = Estimate.builder()
                .clientName(request.getClientName())
                .totalAmount(request.getTotalAmount())
                .validTill(request.getValidTill())
                .status(request.getStatus() != null ? request.getStatus() : EstimateStatus.WAITING)
                .description(request.getDescription())
                .build();

        Estimate saved = estimateRepository.save(estimate);
        return mapToResponse(saved);
    }

    // ✅ Get All
    public List<EstimateResponse> getAllEstimates() {
        return estimateRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get by ID
    public EstimateResponse getEstimateById(Long id) {
        Estimate estimate = estimateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estimate not found with ID: " + id));
        return mapToResponse(estimate);
    }

    // ✅ Get by Status
    public List<EstimateResponse> getEstimatesByStatus(String status) {
        EstimateStatus enumStatus = EstimateStatus.valueOf(status.toUpperCase());
        return estimateRepository.findByStatus(enumStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update Estimate
    public EstimateResponse updateEstimate(Long id, EstimateRequest request) {
        Estimate estimate = estimateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estimate not found with ID: " + id));

        estimate.setClientName(request.getClientName());
        estimate.setTotalAmount(request.getTotalAmount());
        estimate.setValidTill(request.getValidTill());
        estimate.setStatus(request.getStatus());
        estimate.setDescription(request.getDescription());

        Estimate updated = estimateRepository.save(estimate);
        return mapToResponse(updated);
    }

    public void deleteEstimate(Long id) {
        if (!estimateRepository.existsById(id)) {
            throw new RuntimeException("Estimate not found with ID: " + id);
        }
        estimateRepository.deleteById(id);
    }

    private EstimateResponse mapToResponse(Estimate estimate) {
        return EstimateResponse.builder()
                .id(estimate.getId())
                .clientName(estimate.getClientName())
                .totalAmount(estimate.getTotalAmount())
                .validTill(estimate.getValidTill())
                .status(estimate.getStatus())
                .description(estimate.getDescription())
                .createdAt(estimate.getCreatedAt())
                .updatedAt(estimate.getUpdatedAt())
                .build();
    }
}
