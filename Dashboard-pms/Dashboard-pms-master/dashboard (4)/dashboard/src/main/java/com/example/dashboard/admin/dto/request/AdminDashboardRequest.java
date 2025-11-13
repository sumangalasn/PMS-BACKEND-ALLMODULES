package com.example.dashboard.admin.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDashboardRequest {
    private boolean forceRefresh;
    private LocalDate targetDate;
    private String department;
    private boolean includeArchived;
}
