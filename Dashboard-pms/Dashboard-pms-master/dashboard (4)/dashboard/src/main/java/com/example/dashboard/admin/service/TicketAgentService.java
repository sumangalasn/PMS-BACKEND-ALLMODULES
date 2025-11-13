package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TicketAgentRequest;
import com.example.dashboard.admin.dto.response.TicketAgentResponse;
import com.example.dashboard.admin.entity.TicketAgent;
import com.example.dashboard.admin.repository.TicketAgentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketAgentService {

    private final TicketAgentRepository repository;

    // ✅ CREATE
    public TicketAgentResponse createAgent(TicketAgentRequest request) {
        TicketAgent agent = TicketAgent.builder()
                .agentName(request.getAgentName())
                .groupName(request.getGroupName())
                .status(request.getStatus())
                .build();

        repository.save(agent);
        return mapToResponse(agent);
    }

    // ✅ UPDATE
    public TicketAgentResponse updateAgent(Long id, TicketAgentRequest request) {
        TicketAgent agent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));

        agent.setAgentName(request.getAgentName());
        agent.setGroupName(request.getGroupName());
        agent.setStatus(request.getStatus());

        repository.save(agent);
        return mapToResponse(agent);
    }

    // ✅ GET BY ID
    public TicketAgentResponse getAgent(Long id) {
        TicketAgent agent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
        return mapToResponse(agent);
    }

    // ✅ GET ALL
    public List<TicketAgentResponse> getAllAgents() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void deleteAgent(Long id) {
        repository.deleteById(id);
    }

    // ✅ ENTITY → RESPONSE MAPPER
    private TicketAgentResponse mapToResponse(TicketAgent agent) {
        return TicketAgentResponse.builder()
                .id(agent.getId())
                .agentName(agent.getAgentName())
                .groupName(agent.getGroupName())
                .status(agent.getStatus())
                .build();
    }
}
