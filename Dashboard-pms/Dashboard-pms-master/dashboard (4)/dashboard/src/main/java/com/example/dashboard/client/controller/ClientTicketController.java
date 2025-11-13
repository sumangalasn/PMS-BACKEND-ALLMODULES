package com.example.dashboard.client.controller;

import com.example.dashboard.client.dto.request.ClientTicketRequest;
import com.example.dashboard.client.dto.response.ClientTicketResponse;
import com.example.dashboard.client.entity.ClientTicketStatus;
import com.example.dashboard.client.service.ClientTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client/tickets")
@RequiredArgsConstructor
public class ClientTicketController {

    private final ClientTicketService service;

    @PostMapping
    public ClientTicketResponse createTicket(@RequestBody ClientTicketRequest request) {
        return service.createTicket(request);
    }

    @GetMapping
    public List<ClientTicketResponse> getAllTickets() {
        return service.getAllTickets();
    }

    @GetMapping("/{id}")
    public ClientTicketResponse getTicketById(@PathVariable Long id) {
        return service.getTicketById(id);
    }

    @GetMapping("/client/{clientName}")
    public List<ClientTicketResponse> getTicketsByClient(@PathVariable String clientName) {
        return service.getTicketsByClient(clientName);
    }

    @GetMapping("/status/{status}")
    public List<ClientTicketResponse> getTicketsByStatus(@PathVariable ClientTicketStatus status) {
        return service.getTicketsByStatus(status);
    }

    @PutMapping("/{id}")
    public ClientTicketResponse updateTicket(@PathVariable Long id, @RequestBody ClientTicketRequest request) {
        return service.updateTicket(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable Long id) {
        service.deleteTicket(id);
        return "Client ticket deleted successfully!";
    }
}
