package com.example.dashboard.employee.dto.request;

import com.example.dashboard.employee.entity.EmployeeNoticeStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeNoticeRequest {
    private String title;
    private String description;
    private EmployeeNoticeStatus status;
}
