package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.TicketAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketAgentRepository extends JpaRepository<TicketAgent, Long> {
}
