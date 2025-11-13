package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Ticket;
import com.example.dashboard.admin.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    long countByStatus(TicketStatus status);
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    List<Ticket> findByStatusAndCreatedAtBetween(
            TicketStatus status,
            LocalDateTime startDate,
            LocalDateTime endDate
    );
}
