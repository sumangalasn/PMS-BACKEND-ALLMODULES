package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailSettingsResponse {
    private Long id;
    private boolean userRegistration;
    private boolean employeeAssignToProject;
    private boolean newNoticePublished;
    private boolean userAssignToTask;
}
