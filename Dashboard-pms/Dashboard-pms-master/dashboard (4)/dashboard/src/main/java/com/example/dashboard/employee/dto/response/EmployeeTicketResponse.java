package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTicketResponse {
    private Long id;
    private Long employeeId;
    private String subject;
    private String description;
    private String priority;
    private EmployeeTicketStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
