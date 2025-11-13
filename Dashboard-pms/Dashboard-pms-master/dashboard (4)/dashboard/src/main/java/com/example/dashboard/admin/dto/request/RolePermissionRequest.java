package com.example.dashboard.admin.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolePermissionRequest {

    private String roleName;
    private String moduleName;
    private Boolean canAdd;
    private Boolean canView;
    private Boolean canUpdate;
    private Boolean canDelete;
}
