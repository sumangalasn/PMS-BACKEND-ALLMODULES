package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.TaskStatus;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskRequest {
    private String title;
    private String projectName;
    private String taskName;
    private String assignee;
    private LocalDate startDate;
    private LocalDate dueDate;
    private TaskStatus status;
    private String description;
}
