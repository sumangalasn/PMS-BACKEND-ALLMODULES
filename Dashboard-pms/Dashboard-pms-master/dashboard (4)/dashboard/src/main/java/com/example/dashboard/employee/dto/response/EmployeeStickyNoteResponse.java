package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeStickyNoteStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeStickyNoteResponse {
    private Long id;
    private Long employeeId;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private EmployeeStickyNoteStatus status;
}
