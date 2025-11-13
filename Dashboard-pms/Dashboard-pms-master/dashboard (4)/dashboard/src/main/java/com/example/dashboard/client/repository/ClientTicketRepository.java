package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientTicket;
import com.example.dashboard.client.entity.ClientTicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientTicketRepository extends JpaRepository<ClientTicket, Long> {
    List<ClientTicket> findByClientName(String clientName);
    List<ClientTicket> findByStatus(ClientTicketStatus status);
}
