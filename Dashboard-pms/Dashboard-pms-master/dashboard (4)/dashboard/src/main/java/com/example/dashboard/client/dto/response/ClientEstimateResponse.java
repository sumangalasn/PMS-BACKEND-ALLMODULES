package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientEstimateStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientEstimateResponse {
    private Long id;
    private Double totalAmount;
    private LocalDate validTill;
    private ClientEstimateStatus status;
    private String clientName;
    private String projectName;
}
