package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.NoticePriority;
import com.example.dashboard.admin.entity.NoticeStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoticeResponse {
    private Long id;
    private String title;
    private String description;
    private String postedBy;
    private NoticePriority priority;
    private NoticeStatus status;
    private LocalDate expiryDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
