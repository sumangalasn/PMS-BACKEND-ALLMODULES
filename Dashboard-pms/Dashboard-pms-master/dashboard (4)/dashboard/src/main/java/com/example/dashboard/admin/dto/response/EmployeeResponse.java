package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.UserRole;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String designation;
    private String department;
    private UserRole userRole;
    private LocalDateTime createdAt;
}
