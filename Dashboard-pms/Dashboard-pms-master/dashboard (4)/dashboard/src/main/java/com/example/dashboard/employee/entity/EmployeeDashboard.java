package com.example.dashboard.employee.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employee_dashboard")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;
    private String email;
    private String role; // Admin, Employee, etc.

    private int totalProjects;
    private double totalHoursLogged;
    private int totalPendingTasks;
    private int totalCompletedTasks;

    private String workingFrom; // office / home
    private String clockInIp;
    private String clockInTime;
    private String clockOutTime;

    private String overdueTaskTitle;
    private String overdueTaskDueDate;

    private String projectActivity;
    private String userActivity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
