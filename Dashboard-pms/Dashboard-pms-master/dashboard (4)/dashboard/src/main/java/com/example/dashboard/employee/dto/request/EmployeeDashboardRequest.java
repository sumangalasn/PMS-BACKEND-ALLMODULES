package com.example.dashboard.employee.dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDashboardRequest {
    private String employeeName;
    private String email;
    private String role;

    private int totalProjects;
    private double totalHoursLogged;
    private int totalPendingTasks;
    private int totalCompletedTasks;

    private String workingFrom;
    private String clockInIp;
    private String clockInTime;
    private String clockOutTime;

    private String overdueTaskTitle;
    private String overdueTaskDueDate;

    private String projectActivity;
    private String userActivity;
}
