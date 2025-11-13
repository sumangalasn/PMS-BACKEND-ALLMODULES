package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeProjectStatus;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeProjectResponse {
    private Long id;
    private String projectName;
    private List<String> projectMembers;
    private LocalDate deadline;
    private int completedPercentage;
    private String clientName;
    private EmployeeProjectStatus status;
}
