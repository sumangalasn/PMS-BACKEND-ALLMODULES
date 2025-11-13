package com.example.dashboard.employee.dto.request;

import com.example.dashboard.employee.entity.EmployeeStickyNoteStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeStickyNoteRequest {
    private Long employeeId;
    private String title;
    private String content;
    private EmployeeStickyNoteStatus status;
}
