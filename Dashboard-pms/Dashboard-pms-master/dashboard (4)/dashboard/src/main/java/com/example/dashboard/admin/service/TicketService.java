package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TicketRequest;
import com.example.dashboard.admin.dto.response.TicketResponse;
import com.example.dashboard.admin.entity.Ticket;
import com.example.dashboard.admin.entity.TicketStatus;
import com.example.dashboard.admin.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    // ➕ Create Ticket
    public TicketResponse createTicket(TicketRequest request) {
        Ticket ticket = Ticket.builder()
                .subject(request.getSubject())
                .description(request.getDescription())
                .requesterName(request.getRequesterName())
                .requesterEmail(request.getRequesterEmail())
                .status(request.getStatus() != null ? request.getStatus() : TicketStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Ticket savedTicket = ticketRepository.save(ticket);
        return mapToResponse(savedTicket);
    }

    // 📋 Get All Tickets
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔍 Get Ticket by ID
    public TicketResponse getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        return mapToResponse(ticket);
    }

    // 🎯 Get Tickets by Status
    public List<TicketResponse> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 📅 Get Tickets by Date Range
    public List<TicketResponse> getTicketsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return ticketRepository.findAll()
                .stream()
                .filter(ticket ->
                        (ticket.getCreatedAt().isAfter(startDate) || ticket.getCreatedAt().isEqual(startDate)) &&
                                (ticket.getCreatedAt().isBefore(endDate) || ticket.getCreatedAt().isEqual(endDate))
                )
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✏️ Update Ticket
    public TicketResponse updateTicket(Long id, TicketRequest request) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));

        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());
        ticket.setRequesterName(request.getRequesterName());
        ticket.setRequesterEmail(request.getRequesterEmail());
        ticket.setStatus(request.getStatus());
        ticket.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(ticketRepository.save(ticket));
    }

    // ❌ Delete Ticket
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

    // Utility: map entity -> DTO
    private TicketResponse mapToResponse(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .subject(ticket.getSubject())
                .description(ticket.getDescription())
                .requesterName(ticket.getRequesterName())
                .requesterEmail(ticket.getRequesterEmail())
                .status(ticket.getStatus())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
