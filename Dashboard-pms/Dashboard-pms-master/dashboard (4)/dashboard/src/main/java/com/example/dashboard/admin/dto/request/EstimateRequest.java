package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.EstimateStatus;
import lombok.*;
import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstimateRequest {
    private String clientName;
    private Double totalAmount;
    private String currency;
    private LocalDate validTill;
    private EstimateStatus status;
    private String description;
}
