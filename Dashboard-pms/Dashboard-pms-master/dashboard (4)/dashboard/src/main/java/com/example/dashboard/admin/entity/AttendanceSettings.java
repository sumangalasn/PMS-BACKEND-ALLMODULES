package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "attendance_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String officeStartTime;       // e.g., "08:00 AM"
    private String officeEndTime;         // e.g., "07:00 PM"
    private Integer lateMarkAfterMinutes; // e.g., 25
    private Boolean allowSelfClock;       // true or false

    private Boolean monday;
    private Boolean tuesday;
    private Boolean wednesday;
    private Boolean thursday;
    private Boolean friday;
    private Boolean saturday;
    private Boolean sunday;
}
