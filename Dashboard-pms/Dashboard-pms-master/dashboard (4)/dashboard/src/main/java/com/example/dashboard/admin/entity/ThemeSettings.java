package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "theme_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThemeSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String themeType; // e.g., ADMIN_PANEL, PROJECT_ADMIN, EMPLOYEE, CLIENT

    private String headerColor;
    private String sidebarColor;
    private String sidebarTextColor;
    private String linkColor;
}
