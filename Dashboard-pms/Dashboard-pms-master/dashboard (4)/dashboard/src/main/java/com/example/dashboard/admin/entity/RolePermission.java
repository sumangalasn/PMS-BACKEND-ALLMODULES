package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role_permissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolePermission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;     // e.g., "Manager"
    private String moduleName;   // e.g., "Clients"

    private Boolean canAdd;
    private Boolean canView;
    private Boolean canUpdate;
    private Boolean canDelete;
}
