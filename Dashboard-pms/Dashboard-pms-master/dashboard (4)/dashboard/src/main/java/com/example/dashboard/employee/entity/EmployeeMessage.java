package com.example.dashboard.employee.entity;

import com.example.dashboard.employee.entity.EmployeeMessageStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;
    private Long receiverId;

    @Column(length = 1000)
    private String message;

    private LocalDateTime sentAt;

    @Enumerated(EnumType.STRING)
    private EmployeeMessageStatus status;
}
