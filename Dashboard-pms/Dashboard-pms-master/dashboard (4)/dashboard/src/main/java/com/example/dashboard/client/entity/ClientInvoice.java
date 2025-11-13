package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientInvoiceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "client_invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;
    private String invoiceNumber;
    private String currency;
    private Double amount;
    private LocalDate generatedOn;

    @Enumerated(EnumType.STRING)
    private ClientInvoiceStatus status;

    private String clientName;
}
