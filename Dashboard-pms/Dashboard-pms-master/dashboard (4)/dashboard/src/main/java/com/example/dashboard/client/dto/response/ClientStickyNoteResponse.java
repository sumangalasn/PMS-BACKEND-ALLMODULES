package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientStickyNoteResponse {
    private Long id;
    private String noteTitle;
    private String noteContent;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;
    private ClientStickyNoteStatus status;
    private String clientName;
}
