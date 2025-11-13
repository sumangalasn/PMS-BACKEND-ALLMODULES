package com.example.dashboard.admin.dto.request;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceRequest {
    private Long employeeId;
    private LocalDate date;
    private String status;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private String workingFrom;
    private String clockInIp;
    private String clockOutIp;
}
