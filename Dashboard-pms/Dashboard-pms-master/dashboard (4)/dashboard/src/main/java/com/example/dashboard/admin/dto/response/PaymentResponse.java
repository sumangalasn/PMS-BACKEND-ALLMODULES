package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.PaymentStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
    private Long id;
    private String invoiceNumber;
    private Double amount;
    private LocalDate paidOn;
    private PaymentStatus status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
