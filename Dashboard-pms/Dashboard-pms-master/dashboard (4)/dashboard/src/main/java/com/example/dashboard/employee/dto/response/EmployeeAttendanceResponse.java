package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeAttendanceStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeAttendanceResponse {
    private Long id;
    private Long employeeId;
    private LocalDate date;
    private EmployeeAttendanceStatus status;
    private LocalTime clockInTime;
    private LocalTime clockOutTime;
    private String workingFrom;
    private String clockInIp;
    private String clockOutIp;
}
