package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SettingsResponse {

    private Long id;

    // Organization info
    private String companyName;
    private String companyEmail;
    private String companyPhone;
    private String companyWebsite;
    private String companyAddress;
    private String defaultCurrency;
    private String defaultTimezone;
    private String companyLogo;

    // Admin profile info
    private String adminName;
    private String adminEmail;
    private String adminMobile;
    private String adminAddress;
    private String profilePicture;
}
