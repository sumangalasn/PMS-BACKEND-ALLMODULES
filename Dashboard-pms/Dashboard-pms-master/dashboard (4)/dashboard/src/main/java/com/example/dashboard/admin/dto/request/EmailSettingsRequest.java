package com.example.dashboard.admin.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailSettingsRequest {
    private boolean userRegistration;
    private boolean employeeAssignToProject;
    private boolean newNoticePublished;
    private boolean userAssignToTask;
}
