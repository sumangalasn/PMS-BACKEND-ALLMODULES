package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.TicketStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketResponse {
    private Long id;
    private String subject;
    private String description;
    private String requesterName;
    private String requesterEmail;
    private TicketStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
