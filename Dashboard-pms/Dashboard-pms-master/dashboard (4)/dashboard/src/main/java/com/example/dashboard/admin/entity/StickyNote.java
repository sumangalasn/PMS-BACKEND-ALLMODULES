package com.example.dashboard.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sticky_notes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StickyNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(length = 20)
    private String color;

    @Column(nullable = false)
    private String createdBy;

    @Enumerated(EnumType.STRING)
    private NotePriority priority;

    @Enumerated(EnumType.STRING)
    private NoteStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) this.status = NoteStatus.ACTIVE;
        if (this.priority == null) this.priority = NotePriority.MEDIUM;
        if (this.color == null) this.color = "#FFF59D"; // default light yellow
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
