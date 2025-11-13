package com.example.dashboard.employee.entity;

import com.example.dashboard.employee.entity.EmployeeProjectStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "employee_project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    @ElementCollection
    private List<String> projectMembers; // names or employee IDs

    private LocalDate deadline;

    private int completedPercentage;

    private String clientName;

    @Enumerated(EnumType.STRING)
    private EmployeeProjectStatus status;
}
