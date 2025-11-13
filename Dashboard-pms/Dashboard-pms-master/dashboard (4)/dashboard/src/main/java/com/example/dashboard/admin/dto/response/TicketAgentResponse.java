package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketAgentResponse {
    private Long id;
    private String agentName;
    private String groupName;
    private String status;
}
