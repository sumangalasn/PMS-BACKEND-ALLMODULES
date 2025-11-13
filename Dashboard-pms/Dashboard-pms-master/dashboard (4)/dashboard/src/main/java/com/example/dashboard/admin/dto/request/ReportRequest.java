package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportRequest {
    private String reportType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String currency;
}
