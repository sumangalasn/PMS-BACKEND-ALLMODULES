package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceSettingsResponse {

    private Long id;
    private String officeStartTime;
    private String officeEndTime;
    private Integer lateMarkAfterMinutes;
    private Boolean allowSelfClock;

    private Boolean monday;
    private Boolean tuesday;
    private Boolean wednesday;
    private Boolean thursday;
    private Boolean friday;
    private Boolean saturday;
    private Boolean sunday;
}
