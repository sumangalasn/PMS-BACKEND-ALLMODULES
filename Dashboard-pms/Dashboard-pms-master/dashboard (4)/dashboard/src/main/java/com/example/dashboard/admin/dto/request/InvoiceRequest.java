package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.InvoiceStatus;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceRequest {
    private String invoiceNumber;
    private String projectName;
    private Double totalAmount;
    private LocalDate issueDate;
    private InvoiceStatus status;
    private String notes;
}
