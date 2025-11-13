package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "admin_dashboard")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int totalClients;
    private int totalEmployees;
    private int totalProjects;
    private int totalPaidInvoices;
    private int totalHoursLogged;
    private int totalPendingTasks;
    private int totalCompletedTasks;

    @Column(precision = 5, scale = 2)
    private BigDecimal todayAttendancePercentage;

    private int resolvedTickets;
    private int unresolvedTickets;

    @Column(precision = 10, scale = 2)
    private BigDecimal recentEarnings;

    @Column(name = "last_updated_at")
    private LocalDateTime lastUpdatedAt;

    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.lastUpdatedAt = LocalDateTime.now();
    }
}
