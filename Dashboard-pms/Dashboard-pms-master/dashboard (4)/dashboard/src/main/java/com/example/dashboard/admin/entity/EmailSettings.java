package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "email_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean userRegistration;
    private boolean employeeAssignToProject;
    private boolean newNoticePublished;
    private boolean userAssignToTask;
}
