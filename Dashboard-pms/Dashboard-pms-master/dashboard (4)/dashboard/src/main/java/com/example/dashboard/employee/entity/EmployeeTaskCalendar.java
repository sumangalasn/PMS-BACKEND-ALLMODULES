package com.example.dashboard.employee.entity;

import com.example.dashboard.employee.entity.EmployeeTaskCalendarStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employee_task_calendar")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTaskCalendar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String taskName;
    private String description;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private EmployeeTaskCalendarStatus status;
}
