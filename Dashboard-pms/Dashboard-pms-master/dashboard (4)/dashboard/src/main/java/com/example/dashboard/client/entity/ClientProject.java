package com.example.dashboard.client.entity;

import com.example.dashboard.client.entity.ClientProjectStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "client_projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    @ElementCollection
    private List<String> members; // names or employee identifiers

    private LocalDate deadline;
    private Integer completionPercentage; // e.g. 25, 50, etc.

    @Enumerated(EnumType.STRING)
    private ClientProjectStatus status;

    private String clientName;
}
