package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.TicketStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketRequest {
    private String subject;
    private String description;
    private String requesterName;
    private String requesterEmail;
    private TicketStatus status;
}
