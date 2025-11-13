package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceResponse {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private LocalDate date;
    private String status;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private String workingFrom;
}
