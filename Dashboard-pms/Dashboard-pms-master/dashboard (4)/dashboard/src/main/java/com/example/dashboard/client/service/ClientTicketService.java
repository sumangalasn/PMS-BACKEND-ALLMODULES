package com.example.dashboard.client.service;

import com.example.dashboard.client.dto.request.ClientTicketRequest;
import com.example.dashboard.client.dto.response.ClientTicketResponse;
import com.example.dashboard.client.entity.ClientTicket;
import com.example.dashboard.client.entity.ClientTicketStatus;
import com.example.dashboard.client.repository.ClientTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientTicketService {

    private final ClientTicketRepository repository;

    // ✅ Create new ticket
    public ClientTicketResponse createTicket(ClientTicketRequest request) {
        ClientTicket ticket = ClientTicket.builder()
                .ticketSubject(request.getTicketSubject())
                .clientName(request.getClientName())
                .assignedAgent(request.getAssignedAgent())
                .description(request.getDescription())
                .requestedOn(LocalDateTime.now())
                .lastUpdated(LocalDateTime.now())
                .status(request.getStatus() != null ? request.getStatus() : ClientTicketStatus.OPEN)
                .build();

        ClientTicket saved = repository.save(ticket);
        return toResponse(saved);
    }

    // ✅ Get all tickets
    public List<ClientTicketResponse> getAllTickets() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get ticket by ID
    public ClientTicketResponse getTicketById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));
    }

    // ✅ Get tickets by client
    public List<ClientTicketResponse> getTicketsByClient(String clientName) {
        return repository.findByClientName(clientName)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get tickets by status
    public List<ClientTicketResponse> getTicketsByStatus(ClientTicketStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update ticket
    public ClientTicketResponse updateTicket(Long id, ClientTicketRequest request) {
        ClientTicket existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));

        existing.setTicketSubject(request.getTicketSubject());
        existing.setAssignedAgent(request.getAssignedAgent());
        existing.setDescription(request.getDescription());
        existing.setStatus(request.getStatus());
        existing.setLastUpdated(LocalDateTime.now());

        ClientTicket updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete ticket
    public void deleteTicket(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert Entity → DTO
    private ClientTicketResponse toResponse(ClientTicket ticket) {
        return ClientTicketResponse.builder()
                .id(ticket.getId())
                .ticketSubject(ticket.getTicketSubject())
                .clientName(ticket.getClientName())
                .assignedAgent(ticket.getAssignedAgent())
                .description(ticket.getDescription())
                .requestedOn(ticket.getRequestedOn())
                .lastUpdated(ticket.getLastUpdated())
                .status(ticket.getStatus())
                .build();
    }
}
