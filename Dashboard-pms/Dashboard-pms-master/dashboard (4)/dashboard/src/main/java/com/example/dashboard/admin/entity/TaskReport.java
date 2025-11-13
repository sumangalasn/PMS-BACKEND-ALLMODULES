package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "task_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    private LocalDate startDate;
    private LocalDate endDate;

    private int totalTasks;
    private int completedTasks;
    private int pendingTasks;

    @Column(length = 20)
    private String status; // e.g., "COMPLETED", "IN_PROGRESS"

    @Column(nullable = false)
    private String generatedBy;

    private LocalDate generatedDate;

    @PrePersist
    public void onCreate() {
        this.generatedDate = LocalDate.now();
    }
}
