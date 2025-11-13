package com.example.dashboard.employee.dto.request;

import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTicketRequest {
    private Long employeeId;
    private String subject;
    private String description;
    private String priority;
    private EmployeeTicketStatus status; // optional for updates
}
