package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.EstimateRequest;
import com.example.dashboard.admin.dto.response.EstimateResponse;
import com.example.dashboard.admin.service.EstimateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/estimates")
@RequiredArgsConstructor
public class EstimateController {

    private final EstimateService estimateService;

    @PostMapping
    public ResponseEntity<EstimateResponse> createEstimate(@RequestBody EstimateRequest request) {
        return ResponseEntity.ok(estimateService.createEstimate(request));
    }

    @GetMapping
    public ResponseEntity<List<EstimateResponse>> getAllEstimates() {
        return ResponseEntity.ok(estimateService.getAllEstimates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstimateResponse> getEstimateById(@PathVariable Long id) {
        return ResponseEntity.ok(estimateService.getEstimateById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<EstimateResponse>> getEstimatesByStatus(@PathVariable String status) {
        return ResponseEntity.ok(estimateService.getEstimatesByStatus(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstimateResponse> updateEstimate(@PathVariable Long id, @RequestBody EstimateRequest request) {
        return ResponseEntity.ok(estimateService.updateEstimate(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEstimate(@PathVariable Long id) {
        estimateService.deleteEstimate(id);
        return ResponseEntity.ok("Estimate deleted successfully");
    }
}
