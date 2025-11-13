package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.NoticePriority;
import com.example.dashboard.admin.entity.NoticeStatus;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoticeRequest {
    private String title;
    private String description;
    private String postedBy;
    private NoticePriority priority;
    private NoticeStatus status;
    private LocalDate expiryDate;
}
