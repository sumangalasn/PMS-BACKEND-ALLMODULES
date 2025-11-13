package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientEstimateStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "client_estimates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientEstimate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double totalAmount;

    private LocalDate validTill;

    @Enumerated(EnumType.STRING)
    private ClientEstimateStatus status;

    private String clientName;

    private String projectName;
}
