package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeTicketRequest;
import com.example.dashboard.employee.dto.response.EmployeeTicketResponse;
import com.example.dashboard.employee.entity.EmployeeTicketStatus;
import com.example.dashboard.employee.service.EmployeeTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/tickets")
@RequiredArgsConstructor
public class EmployeeTicketController {

    private final EmployeeTicketService service;

    @PostMapping
    public EmployeeTicketResponse createTicket(@RequestBody EmployeeTicketRequest request) {
        return service.createTicket(request);
    }

    @GetMapping
    public List<EmployeeTicketResponse> getAllTickets() {
        return service.getAllTickets();
    }

    @GetMapping("/{id}")
    public EmployeeTicketResponse getTicketById(@PathVariable Long id) {
        return service.getTicketById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeTicketResponse> getTicketsByEmployee(@PathVariable Long employeeId) {
        return service.getTicketsByEmployee(employeeId);
    }

    @GetMapping("/status/{status}")
    public List<EmployeeTicketResponse> getTicketsByStatus(@PathVariable EmployeeTicketStatus status) {
        return service.getTicketsByStatus(status);
    }

    @PutMapping("/{id}")
    public EmployeeTicketResponse updateTicket(@PathVariable Long id, @RequestBody EmployeeTicketRequest request) {
        return service.updateTicket(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable Long id) {
        service.deleteTicket(id);
        return "Ticket deleted successfully!";
    }
}
