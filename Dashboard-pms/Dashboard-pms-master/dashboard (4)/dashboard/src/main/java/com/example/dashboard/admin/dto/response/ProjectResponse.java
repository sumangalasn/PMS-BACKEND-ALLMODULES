package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.ProjectStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {
    private Long id;
    private String projectName;
    private List<String> projectMembers;
    private LocalDate deadline;
    private String clientName;
    private ProjectStatus status;
    private Integer completionPercentage;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
