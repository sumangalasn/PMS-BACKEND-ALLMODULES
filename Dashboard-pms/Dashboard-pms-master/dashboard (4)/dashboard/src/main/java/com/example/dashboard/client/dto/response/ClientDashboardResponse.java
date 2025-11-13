package com.example.dashboard.client.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDashboardResponse {
    private Long id;
    private String clientName;
    private Integer totalProjects;
    private Integer pendingIssues;
    private Double totalPaidAmount;
    private Double totalOutstandingPayment;
    private String pendingIssuesDescription;
    private String projectActivityTimeline;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
