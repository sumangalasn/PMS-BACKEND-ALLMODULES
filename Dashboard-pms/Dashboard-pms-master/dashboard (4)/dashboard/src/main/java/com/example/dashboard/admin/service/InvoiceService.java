package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.InvoiceRequest;
import com.example.dashboard.admin.dto.response.InvoiceResponse;
import com.example.dashboard.admin.entity.Invoice;
import com.example.dashboard.admin.entity.InvoiceStatus;
import com.example.dashboard.admin.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceResponse createInvoice(InvoiceRequest request) {
        Invoice invoice = Invoice.builder()
                .invoiceNumber(request.getInvoiceNumber())
                .projectName(request.getProjectName())
                .totalAmount(request.getTotalAmount())
                .issueDate(request.getIssueDate())
                .status(request.getStatus() != null ? request.getStatus() : InvoiceStatus.UNPAID)
                .notes(request.getNotes())
                .build();

        invoiceRepository.save(invoice);
        return mapToResponse(invoice);
    }

    public List<InvoiceResponse> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public InvoiceResponse getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found with ID: " + id));
        return mapToResponse(invoice);
    }

    public List<InvoiceResponse> getInvoicesByStatus(String status) {
        InvoiceStatus invoiceStatus = InvoiceStatus.valueOf(status.toUpperCase());
        return invoiceRepository.findByStatus(invoiceStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public InvoiceResponse updateInvoice(Long id, InvoiceRequest request) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found with ID: " + id));

        invoice.setInvoiceNumber(request.getInvoiceNumber());
        invoice.setProjectName(request.getProjectName());
        invoice.setTotalAmount(request.getTotalAmount());
        invoice.setIssueDate(request.getIssueDate());
        invoice.setStatus(request.getStatus());
        invoice.setNotes(request.getNotes());

        invoiceRepository.save(invoice);
        return mapToResponse(invoice);
    }

    public void deleteInvoice(Long id) {
        invoiceRepository.deleteById(id);
    }

    private InvoiceResponse mapToResponse(Invoice invoice) {
        return InvoiceResponse.builder()
                .id(invoice.getId())
                .invoiceNumber(invoice.getInvoiceNumber())
                .projectName(invoice.getProjectName())
                .totalAmount(invoice.getTotalAmount())
                .issueDate(invoice.getIssueDate())
                .status(invoice.getStatus())
                .notes(invoice.getNotes())
                .createdAt(invoice.getCreatedAt())
                .updatedAt(invoice.getUpdatedAt())
                .build();
    }
}
