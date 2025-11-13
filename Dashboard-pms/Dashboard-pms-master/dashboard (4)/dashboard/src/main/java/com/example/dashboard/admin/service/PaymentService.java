package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.PaymentRequest;
import com.example.dashboard.admin.dto.response.PaymentResponse;
import com.example.dashboard.admin.entity.Payment;
import com.example.dashboard.admin.entity.PaymentStatus;
import com.example.dashboard.admin.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentResponse addPayment(PaymentRequest request) {
        Payment payment = Payment.builder()
                .invoiceNumber(request.getInvoiceNumber())
                .amount(request.getAmount())
                .paidOn(request.getPaidOn())
                .status(request.getStatus() != null ? request.getStatus() : PaymentStatus.PENDING)
                .notes(request.getNotes())
                .build();

        paymentRepository.save(payment);
        return mapToResponse(payment);
    }

    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + id));
        return mapToResponse(payment);
    }

    public List<PaymentResponse> getPaymentsByStatus(String status) {
        PaymentStatus paymentStatus = PaymentStatus.valueOf(status.toUpperCase());
        return paymentRepository.findByStatus(paymentStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PaymentResponse updatePayment(Long id, PaymentRequest request) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + id));

        payment.setInvoiceNumber(request.getInvoiceNumber());
        payment.setAmount(request.getAmount());
        payment.setPaidOn(request.getPaidOn());
        payment.setStatus(request.getStatus());
        payment.setNotes(request.getNotes());

        paymentRepository.save(payment);
        return mapToResponse(payment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .invoiceNumber(payment.getInvoiceNumber())
                .amount(payment.getAmount())
                .paidOn(payment.getPaidOn())
                .status(payment.getStatus())
                .notes(payment.getNotes())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }
}
