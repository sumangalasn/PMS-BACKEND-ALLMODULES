package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.EventStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventRequest {
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String color;
    private EventStatus status;
    private String createdBy;
    private String location;
    public LocalDate getEventDate() {
        return this.startDate;
    }
}
