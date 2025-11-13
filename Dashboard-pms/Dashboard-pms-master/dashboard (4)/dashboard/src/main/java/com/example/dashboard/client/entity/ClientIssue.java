package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientIssueStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "client_issues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    @Column(length = 2000)
    private String issueDescription;

    @Enumerated(EnumType.STRING)
    private ClientIssueStatus status;

    private LocalDate createdOn;

    private String clientName;
}
