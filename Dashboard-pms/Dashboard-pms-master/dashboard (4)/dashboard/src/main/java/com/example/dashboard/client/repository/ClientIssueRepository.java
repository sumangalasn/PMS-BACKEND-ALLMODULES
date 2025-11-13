package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientIssue;
import com.example.dashboard.client.entity.ClientIssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientIssueRepository extends JpaRepository<ClientIssue, Long> {
    List<ClientIssue> findByClientName(String clientName);
    List<ClientIssue> findByStatus(ClientIssueStatus status);
}
