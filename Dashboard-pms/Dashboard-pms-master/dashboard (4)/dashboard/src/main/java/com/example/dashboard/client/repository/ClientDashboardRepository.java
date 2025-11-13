package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientDashboardRepository extends JpaRepository<ClientDashboard, Long> {
}
