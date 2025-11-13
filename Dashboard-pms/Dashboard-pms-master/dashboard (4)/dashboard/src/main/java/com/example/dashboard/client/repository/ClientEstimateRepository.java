package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientEstimate;
import com.example.dashboard.client.entity.ClientEstimateStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientEstimateRepository extends JpaRepository<ClientEstimate, Long> {
    List<ClientEstimate> findByClientName(String clientName);
    List<ClientEstimate> findByStatus(ClientEstimateStatus status);
}
