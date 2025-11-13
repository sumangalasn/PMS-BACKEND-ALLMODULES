package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "time_log_reports")
public class TimeLogReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate logDate = LocalDate.now();

    private Double hoursLogged = 0.0;

    @Column(length = 100)
    private String projectName = "Default Project";

    @Column(length = 100)
    private String employeeName = "Unknown";

    private String description = "No description available";
}
