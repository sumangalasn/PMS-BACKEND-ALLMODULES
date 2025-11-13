package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientEstimateRequest;
import com.example.dashboard.client.dto.response.ClientEstimateResponse;
import com.example.dashboard.client.entity.ClientEstimateStatus;
import com.example.dashboard.client.service.ClientEstimateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/estimates")
@RequiredArgsConstructor
public class ClientEstimateController {

    private final ClientEstimateService service;

    @PostMapping
    public ClientEstimateResponse createEstimate(@RequestBody ClientEstimateRequest request) {
        return service.createEstimate(request);
    }

    @GetMapping
    public List<ClientEstimateResponse> getAllEstimates() {
        return service.getAllEstimates();
    }

    @GetMapping("/{id}")
    public ClientEstimateResponse getEstimateById(@PathVariable Long id) {
        return service.getEstimateById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientEstimateResponse> getEstimatesByClient(@PathVariable String clientName) {
        return service.getEstimatesByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientEstimateResponse> getEstimatesByStatus(@PathVariable ClientEstimateStatus status) {
        return service.getEstimatesByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientEstimateResponse updateEstimate(@PathVariable Long id, @RequestBody ClientEstimateRequest request) {
        return service.updateEstimate(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteEstimate(@PathVariable Long id) {
        service.deleteEstimate(id);
        return "Estimate deleted successfully!";
    }
}
