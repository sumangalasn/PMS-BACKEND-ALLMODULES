package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.NotePriority;
import com.example.dashboard.admin.entity.NoteStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StickyNoteRequest {
    private String title;
    private String content;
    private String color;
    private String createdBy;
    private NotePriority priority;
    private NoteStatus status;
}
