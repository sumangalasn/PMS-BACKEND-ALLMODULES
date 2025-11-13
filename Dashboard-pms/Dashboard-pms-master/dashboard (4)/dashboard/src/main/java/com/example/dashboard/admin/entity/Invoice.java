package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "invoice_number", nullable = false, unique = true)
    private String invoiceNumber; // Shown in UI as Invoice #

    @Column(nullable = false)
    private String projectName; // Matches “Project” in UI

    @Column(nullable = false)
    private Double totalAmount; // Matches “Total”

    @Column(nullable = false)
    private LocalDate issueDate; // Matches “Issue Date”

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceStatus status; // UNPAID, PAID, CANCELLED, OVERDUE

    @Column(length = 255)
    private String notes; // Optional field

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = InvoiceStatus.UNPAID;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
