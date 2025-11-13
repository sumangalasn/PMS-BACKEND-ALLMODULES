package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientProject;
import com.example.dashboard.client.entity.ClientProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientProjectRepository extends JpaRepository<ClientProject, Long> {
    List<ClientProject> findByClientName(String clientName);
    List<ClientProject> findByStatus(ClientProjectStatus status);
}
