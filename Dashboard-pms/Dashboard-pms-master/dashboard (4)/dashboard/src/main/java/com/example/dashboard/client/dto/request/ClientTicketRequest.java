package com.example.dashboard.client.dto.request;

import com.example.dashboard.client.entity.ClientTicketStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientTicketRequest {
    private String ticketSubject;
    private String clientName;
    private String assignedAgent;
    private String description;
    private ClientTicketStatus status;
}
