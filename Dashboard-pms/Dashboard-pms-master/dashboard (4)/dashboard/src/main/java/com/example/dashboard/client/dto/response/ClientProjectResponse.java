package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientProjectStatus;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientProjectResponse {
    private Long id;
    private String projectName;
    private List<String> members;
    private LocalDate deadline;
    private Integer completionPercentage;
    private ClientProjectStatus status;
    private String clientName;
}
