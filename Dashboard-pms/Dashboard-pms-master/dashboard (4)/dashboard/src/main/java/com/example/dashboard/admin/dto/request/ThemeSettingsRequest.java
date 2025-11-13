package com.example.dashboard.admin.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThemeSettingsRequest {

    private String themeType;
    private String headerColor;
    private String sidebarColor;
    private String sidebarTextColor;
    private String linkColor;
}
