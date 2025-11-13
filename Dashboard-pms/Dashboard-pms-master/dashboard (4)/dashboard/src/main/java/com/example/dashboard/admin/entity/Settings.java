package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Settings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Organization Settings ---
    private String companyName;
    private String companyEmail;
    private String companyPhone;
    private String companyWebsite;
    private String companyAddress;
    private String defaultCurrency;
    private String defaultTimezone;

    // Store logo file name or URL
    private String companyLogo;

    // --- Profile Settings ---
    private String adminName;
    private String adminEmail;
    private String adminPassword; // Encrypted in service layer
    private String adminMobile;
    private String adminAddress;

    // Store profile picture file name or URL
    private String profilePicture;
}
