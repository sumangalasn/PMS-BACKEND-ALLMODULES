package com.example.dashboard.employee.dto.response;

import com.example.dashboard.employee.entity.EmployeeMessageStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeMessageResponse {
    private Long id;
    private Long senderId;
    private Long receiverId;
    private String message;
    private LocalDateTime sentAt;
    private EmployeeMessageStatus status;
}
