package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.PaymentStatus;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {
    private String invoiceNumber;
    private Double amount;
    private LocalDate paidOn;
    private PaymentStatus status;
    private String notes;
}
