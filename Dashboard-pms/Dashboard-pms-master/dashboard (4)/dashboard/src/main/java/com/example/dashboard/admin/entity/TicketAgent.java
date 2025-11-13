package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ticket_agents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String agentName;
    private String groupName;
    private String status; // "enabled" or "disabled"
}
