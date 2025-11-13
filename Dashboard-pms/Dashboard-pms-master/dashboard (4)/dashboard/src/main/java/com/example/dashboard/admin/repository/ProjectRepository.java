package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Project;
import com.example.dashboard.admin.entity.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByStatus(ProjectStatus status);
    List<Project> findByClientNameContainingIgnoreCase(String clientName);
}
