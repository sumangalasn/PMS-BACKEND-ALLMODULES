package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "client_sticky_notes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientStickyNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String noteTitle;

    @Column(length = 3000)
    private String noteContent;

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;

    @Enumerated(EnumType.STRING)
    private ClientStickyNoteStatus status;

    private String clientName;
}
