package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "finance_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinanceReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;           // e.g., 2025-11-11
    private Double earnings;          // e.g., 2000.50
    private String currency;          // e.g., "USD", "INR"

    private String description;       // e.g., "Project A payment"
}
