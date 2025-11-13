package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.NotePriority;
import com.example.dashboard.admin.entity.NoteStatus;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StickyNoteResponse {
    private Long id;
    private String title;
    private String content;
    private String color;
    private String createdBy;
    private NotePriority priority;
    private NoteStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
