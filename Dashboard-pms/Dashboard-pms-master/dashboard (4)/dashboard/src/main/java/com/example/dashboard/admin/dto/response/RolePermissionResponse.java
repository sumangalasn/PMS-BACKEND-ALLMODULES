package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolePermissionResponse {

    private Long id;
    private String roleName;
    private String moduleName;
    private Boolean canAdd;
    private Boolean canView;
    private Boolean canUpdate;
    private Boolean canDelete;
}
