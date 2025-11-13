package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientInvoiceRequest;
import com.example.dashboard.client.dto.response.ClientInvoiceResponse;
import com.example.dashboard.client.entity.ClientInvoice;
import com.example.dashboard.client.entity.ClientInvoiceStatus;
import com.example.dashboard.client.repository.ClientInvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientInvoiceService {

    private final ClientInvoiceRepository repository;

    public ClientInvoiceResponse createInvoice(ClientInvoiceRequest request) {
        ClientInvoice invoice = ClientInvoice.builder()
                .projectName(request.getProjectName())
                .invoiceNumber(request.getInvoiceNumber())
                .currency(request.getCurrency())
                .amount(request.getAmount())
                .generatedOn(request.getGeneratedOn())
                .status(request.getStatus() != null ? request.getStatus() : ClientInvoiceStatus.PENDING)
                .clientName(request.getClientName())
                .build();

        ClientInvoice saved = repository.save(invoice);
        return toResponse(saved);
    }
    public List<ClientInvoiceResponse> getAllInvoices() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public ClientInvoiceResponse getInvoiceById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Invoice not found with ID: " + id));
    }
    public List<ClientInvoiceResponse> getInvoicesByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public List<ClientInvoiceResponse> getInvoicesByStatus(ClientInvoiceStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ClientInvoiceResponse updateInvoice(Long id, ClientInvoiceRequest request) {
        ClientInvoice existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found with ID: " + id));

        existing.setProjectName(request.getProjectName());
        existing.setInvoiceNumber(request.getInvoiceNumber());
        existing.setCurrency(request.getCurrency());
        existing.setAmount(request.getAmount());
        existing.setGeneratedOn(request.getGeneratedOn());
        existing.setStatus(request.getStatus());
        existing.setClientName(request.getClientName());

        ClientInvoice updated = repository.save(existing);
        return toResponse(updated);
    }

    public void deleteInvoice(Long id) {
        repository.deleteById(id);
    }
    private ClientInvoiceResponse toResponse(ClientInvoice invoice) {
        return ClientInvoiceResponse.builder()
                .id(invoice.getId())
                .projectName(invoice.getProjectName())
                .invoiceNumber(invoice.getInvoiceNumber())
                .currency(invoice.getCurrency())
                .amount(invoice.getAmount())
                .generatedOn(invoice.getGeneratedOn())
                .status(invoice.getStatus())
                .clientName(invoice.getClientName())
                .build();
    }
}
