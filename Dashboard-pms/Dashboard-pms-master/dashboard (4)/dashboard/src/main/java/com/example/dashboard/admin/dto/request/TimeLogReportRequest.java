package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeLogReportRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private String projectName;
}
