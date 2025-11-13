package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientTicketStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientTicketResponse {
    private Long id;
    private String ticketSubject;
    private String clientName;
    private String assignedAgent;
    private String description;
    private LocalDateTime requestedOn;
    private LocalDateTime lastUpdated;
    private ClientTicketStatus status;
}
