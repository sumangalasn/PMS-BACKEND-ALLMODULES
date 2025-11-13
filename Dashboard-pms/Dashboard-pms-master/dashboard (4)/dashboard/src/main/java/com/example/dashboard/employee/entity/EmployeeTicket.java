package com.example.dashboard.employee.entity;

import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee_tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String subject;
    private String description;
    private String priority; // Low, Medium, High

    @Enumerated(EnumType.STRING)
    private EmployeeTicketStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
