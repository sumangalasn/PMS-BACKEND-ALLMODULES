package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientInvoice;
import com.example.dashboard.client.entity.ClientInvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientInvoiceRepository extends JpaRepository<ClientInvoice, Long> {
    List<ClientInvoice> findByClientName(String clientName);
    List<ClientInvoice> findByStatus(ClientInvoiceStatus status);
}
