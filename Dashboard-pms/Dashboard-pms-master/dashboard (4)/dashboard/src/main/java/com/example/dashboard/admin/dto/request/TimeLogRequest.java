package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeLogRequest {
    private String projectName;
    private String employeeName;  // ✅ Added
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String memo;
}
