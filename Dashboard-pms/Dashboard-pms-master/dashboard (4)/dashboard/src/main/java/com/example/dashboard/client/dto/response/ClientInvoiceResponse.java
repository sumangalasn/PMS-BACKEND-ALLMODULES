package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientInvoiceStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientInvoiceResponse {
    private Long id;
    private String projectName;
    private String invoiceNumber;
    private String currency;
    private Double amount;
    private LocalDate generatedOn;
    private ClientInvoiceStatus status;
    private String clientName;
}
