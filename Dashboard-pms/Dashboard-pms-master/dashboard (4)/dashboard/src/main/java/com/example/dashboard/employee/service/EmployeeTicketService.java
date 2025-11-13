package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeTicketRequest;
import com.example.dashboard.employee.dto.response.EmployeeTicketResponse;
import com.example.dashboard.employee.entity.EmployeeTicket;
import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import com.example.dashboard.employee.repository.EmployeeTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeTicketService {

    private final EmployeeTicketRepository repository;

    // ✅ Create new ticket
    public EmployeeTicketResponse createTicket(EmployeeTicketRequest request) {
        EmployeeTicket ticket = EmployeeTicket.builder()
                .employeeId(request.getEmployeeId())
                .subject(request.getSubject())
                .description(request.getDescription())
                .priority(request.getPriority())
                .status(EmployeeTicketStatus.OPEN)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        EmployeeTicket saved = repository.save(ticket);
        return toResponse(saved);
    }

    // ✅ Get all tickets
    public List<EmployeeTicketResponse> getAllTickets() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get ticket by ID
    public EmployeeTicketResponse getTicketById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));
    }

    // ✅ Get tickets by Employee
    public List<EmployeeTicketResponse> getTicketsByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get tickets by Status
    public List<EmployeeTicketResponse> getTicketsByStatus(EmployeeTicketStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update ticket
    public EmployeeTicketResponse updateTicket(Long id, EmployeeTicketRequest request) {
        EmployeeTicket existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));

        existing.setSubject(request.getSubject());
        existing.setDescription(request.getDescription());
        existing.setPriority(request.getPriority());
        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }
        existing.setUpdatedAt(LocalDateTime.now());

        EmployeeTicket updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete ticket
    public void deleteTicket(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert entity to response
    private EmployeeTicketResponse toResponse(EmployeeTicket ticket) {
        return EmployeeTicketResponse.builder()
                .id(ticket.getId())
                .employeeId(ticket.getEmployeeId())
                .subject(ticket.getSubject())
                .description(ticket.getDescription())
                .priority(ticket.getPriority())
                .status(ticket.getStatus())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
