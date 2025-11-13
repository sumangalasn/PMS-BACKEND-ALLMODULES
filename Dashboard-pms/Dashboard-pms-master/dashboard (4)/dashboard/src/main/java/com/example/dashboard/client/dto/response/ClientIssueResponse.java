package com.example.dashboard.client.dto.response;

import com.example.dashboard.client.entity.ClientIssueStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientIssueResponse {
    private Long id;
    private String projectName;
    private String issueDescription;
    private ClientIssueStatus status;
    private LocalDate createdOn;
    private String clientName;
}
