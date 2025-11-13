package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.TaskStatus;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {
    private Long id;
    private String title;       // ✅ Add this
    private String projectName;
    private String taskName;
    private String assignee;
    private LocalDate startDate;
    private LocalDate dueDate;
    private TaskStatus status;
    private String description;
}
