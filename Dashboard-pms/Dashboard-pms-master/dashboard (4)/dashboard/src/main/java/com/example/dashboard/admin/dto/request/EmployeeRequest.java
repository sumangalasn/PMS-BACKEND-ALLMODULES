package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.UserRole;
import lombok.Data;

@Data
public class EmployeeRequest {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private String department;
    private UserRole userRole;
}
