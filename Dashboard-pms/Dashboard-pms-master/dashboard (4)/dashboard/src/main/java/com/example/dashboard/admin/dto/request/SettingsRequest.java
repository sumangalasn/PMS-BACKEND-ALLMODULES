package com.example.dashboard.admin.dto.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SettingsRequest {
    private String companyName;
    private String companyEmail;
    private String companyPhone;
    private String companyWebsite;
    private String companyAddress;
    private String defaultCurrency;
    private String defaultTimezone;
    private MultipartFile companyLogo;
    private String adminName;
    private String adminEmail;
    private String adminPassword;
    private String adminMobile;
    private String adminAddress;
    private MultipartFile profilePicture;
}
