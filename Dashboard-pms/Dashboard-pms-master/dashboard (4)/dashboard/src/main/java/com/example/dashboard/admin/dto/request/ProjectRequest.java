package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.ProjectStatus;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectRequest {
    private String projectName;
    private List<String> projectMembers;
    private LocalDate deadline;
    private String clientName;
    private ProjectStatus status;
    private Integer completionPercentage;
    private String description;
}
