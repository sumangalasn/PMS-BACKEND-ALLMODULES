package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskReportRequest {
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String generatedBy;
}
