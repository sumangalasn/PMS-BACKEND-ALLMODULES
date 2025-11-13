package com.example.dashboard.employee.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDashboardResponse {
    private Long id;
    private String employeeName;
    private String role;

    private int totalProjects;
    private double totalHoursLogged;
    private int totalPendingTasks;
    private int totalCompletedTasks;

    private String workingFrom;
    private String clockInTime;
    private String clockOutTime;

    private String overdueTaskTitle;
    private String overdueTaskDueDate;

    private String projectActivity;
    private String userActivity;
}
