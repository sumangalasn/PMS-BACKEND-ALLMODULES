package com.example.dashboard.admin.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketAgentRequest {
    private String agentName;
    private String groupName;
    private String status;
}
