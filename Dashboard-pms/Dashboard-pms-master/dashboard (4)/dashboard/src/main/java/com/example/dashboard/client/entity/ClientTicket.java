package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientTicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "client_tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticketSubject;

    private String clientName;

    private String assignedAgent;

    private LocalDateTime requestedOn;

    private LocalDateTime lastUpdated;

    @Enumerated(EnumType.STRING)
    private ClientTicketStatus status;

    @Column(length = 2000)
    private String description;
}
