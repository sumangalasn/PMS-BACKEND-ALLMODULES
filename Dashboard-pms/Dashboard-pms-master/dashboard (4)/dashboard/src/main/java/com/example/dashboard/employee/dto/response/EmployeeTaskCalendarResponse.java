package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeTaskCalendarStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTaskCalendarResponse {
    private Long id;
    private Long employeeId;
    private String taskName;
    private String description;
    private LocalDate dueDate;
    private EmployeeTaskCalendarStatus status;
}
