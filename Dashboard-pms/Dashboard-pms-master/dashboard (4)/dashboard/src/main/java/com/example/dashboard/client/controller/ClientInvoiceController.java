package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientInvoiceRequest;
import com.example.dashboard.client.dto.response.ClientInvoiceResponse;
import com.example.dashboard.client.entity.ClientInvoiceStatus;
import com.example.dashboard.client.service.ClientInvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/invoices")
@RequiredArgsConstructor
public class ClientInvoiceController {

    private final ClientInvoiceService service;

    @PostMapping
    public ClientInvoiceResponse createInvoice(@RequestBody ClientInvoiceRequest request) {
        return service.createInvoice(request);
    }

    @GetMapping
    public List<ClientInvoiceResponse> getAllInvoices() {
        return service.getAllInvoices();
    }

    @GetMapping("/{id}")
    public ClientInvoiceResponse getInvoiceById(@PathVariable Long id) {
        return service.getInvoiceById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientInvoiceResponse> getInvoicesByClient(@PathVariable String clientName) {
        return service.getInvoicesByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientInvoiceResponse> getInvoicesByStatus(@PathVariable ClientInvoiceStatus status) {
        return service.getInvoicesByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientInvoiceResponse updateInvoice(@PathVariable Long id, @RequestBody ClientInvoiceRequest request) {
        return service.updateInvoice(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteInvoice(@PathVariable Long id) {
        service.deleteInvoice(id);
        return "Invoice deleted successfully!";
    }
}
