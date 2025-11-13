package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeNoticeStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeNoticeResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private EmployeeNoticeStatus status;
}
