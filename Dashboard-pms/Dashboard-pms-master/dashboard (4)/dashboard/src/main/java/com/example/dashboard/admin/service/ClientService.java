package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.ClientRequest;
import com.example.dashboard.admin.dto.response.ClientResponse;
import com.example.dashboard.admin.entity.Client;
import com.example.dashboard.admin.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientResponse addClient(ClientRequest req) {
        Client client = Client.builder()
                .name(req.getName())
                .companyName(req.getCompanyName())
                .email(req.getEmail())
                .build();
        clientRepository.save(client);
        return mapToResponse(client);
    }

    public List<ClientResponse> getAllClients() {
        return clientRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ClientResponse getClientById(Long id) {
        return clientRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + id));
    }

    public ClientResponse updateClient(Long id, ClientRequest req) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        client.setName(req.getName());
        client.setCompanyName(req.getCompanyName());
        client.setEmail(req.getEmail());
        clientRepository.save(client);
        return mapToResponse(client);
    }

    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    private ClientResponse mapToResponse(Client client) {
        return ClientResponse.builder()
                .id(client.getId())
                .name(client.getName())
                .companyName(client.getCompanyName())
                .email(client.getEmail())
                .createdAt(client.getCreatedAt())
                .build();
    }
}
