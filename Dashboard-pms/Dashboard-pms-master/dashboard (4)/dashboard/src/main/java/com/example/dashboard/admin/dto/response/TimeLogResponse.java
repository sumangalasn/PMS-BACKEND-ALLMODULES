package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeLogResponse {
    private Long id;
    private String projectName;
    private String employeeName;  // ✅ Added
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double totalHours;
    private String memo;
    private LocalDateTime createdAt;
}
