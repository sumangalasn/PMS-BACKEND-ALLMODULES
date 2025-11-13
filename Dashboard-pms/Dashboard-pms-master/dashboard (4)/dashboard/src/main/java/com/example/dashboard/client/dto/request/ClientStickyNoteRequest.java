package com.example.dashboard.client.dto.request;

import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientStickyNoteRequest {
    private String noteTitle;
    private String noteContent;
    private ClientStickyNoteStatus status;
    private String clientName;
}
