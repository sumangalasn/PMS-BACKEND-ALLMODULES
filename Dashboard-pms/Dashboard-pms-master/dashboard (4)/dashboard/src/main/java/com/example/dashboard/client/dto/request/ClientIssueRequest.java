package com.example.dashboard.client.dto.request;

import com.example.dashboard.client.entity.ClientIssueStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientIssueRequest {
    private String projectName;
    private String issueDescription;
    private ClientIssueStatus status;
    private String clientName;
}
