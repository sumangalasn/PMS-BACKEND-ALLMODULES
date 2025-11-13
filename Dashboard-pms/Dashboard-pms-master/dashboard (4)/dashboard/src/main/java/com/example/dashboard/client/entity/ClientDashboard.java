package com.example.dashboard.client.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "client_dashboard")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientName;
    private Integer totalProjects;
    private Integer pendingIssues;
    private Double totalPaidAmount;
    private Double totalOutstandingPayment;

    @Column(length = 2000)
    private String pendingIssuesDescription;

    @Column(length = 2000)
    private String projectActivityTimeline;  // Can store as a concatenated string or JSON string

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
