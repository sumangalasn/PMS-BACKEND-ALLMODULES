package com.example.dashboard.admin.dto.response;

import com.example.dashboard.admin.entity.EstimateStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstimateResponse {
    private Long id;
    private String clientName;
    private Double totalAmount;
    private String currency;
    private LocalDate validTill;
    private EstimateStatus status;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
