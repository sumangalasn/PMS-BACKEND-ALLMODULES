package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThemeSettingsResponse {

    private Long id;
    private String themeType;
    private String headerColor;
    private String sidebarColor;
    private String sidebarTextColor;
    private String linkColor;
}
