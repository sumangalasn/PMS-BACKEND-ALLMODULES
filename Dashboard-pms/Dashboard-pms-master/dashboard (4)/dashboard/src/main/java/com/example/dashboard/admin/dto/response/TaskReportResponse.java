package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskReportResponse {
    private Long id;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalTasks;
    private int completedTasks;
    private int pendingTasks;
    private String status;
    private String generatedBy;
    private LocalDate generatedDate;
}
