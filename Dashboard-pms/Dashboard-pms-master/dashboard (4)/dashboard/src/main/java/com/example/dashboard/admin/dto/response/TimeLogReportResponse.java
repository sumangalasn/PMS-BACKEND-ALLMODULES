package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeLogReportResponse {
    private LocalDate logDate;
    private String projectName;
    private Double hoursLogged;
    private String employeeName;
}
