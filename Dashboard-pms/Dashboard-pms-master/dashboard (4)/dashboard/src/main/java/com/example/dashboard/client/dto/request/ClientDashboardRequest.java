package com.example.dashboard.client.dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDashboardRequest {
    private String clientName;
    private Integer totalProjects;
    private Integer pendingIssues;
    private Double totalPaidAmount;
    private Double totalOutstandingPayment;
    private String pendingIssuesDescription;
    private String projectActivityTimeline;
}
