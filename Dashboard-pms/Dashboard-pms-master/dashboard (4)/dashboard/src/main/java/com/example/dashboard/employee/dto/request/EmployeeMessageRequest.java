package com.example.dashboard.employee.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeMessageRequest {
    private Long senderId;
    private Long receiverId;
    private String message;
}
