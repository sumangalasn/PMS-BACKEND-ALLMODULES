package com.example.dashboard.employee.entity;

import com.example.dashboard.employee.entity.EmployeeAttendanceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "employee_attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private EmployeeAttendanceStatus status;

    private LocalTime clockInTime;
    private LocalTime clockOutTime;
    private String workingFrom;

    private String clockInIp;
    private String clockOutIp;
}
