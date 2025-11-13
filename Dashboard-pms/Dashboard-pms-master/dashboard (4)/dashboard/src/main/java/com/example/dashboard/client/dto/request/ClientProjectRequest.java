package com.example.dashboard.client.dto.request;

import com.example.dashboard.client.entity.ClientProjectStatus;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientProjectRequest {
    private String projectName;
    private List<String> members;
    private LocalDate deadline;
    private Integer completionPercentage;
    private ClientProjectStatus status;
    private String clientName;
}
