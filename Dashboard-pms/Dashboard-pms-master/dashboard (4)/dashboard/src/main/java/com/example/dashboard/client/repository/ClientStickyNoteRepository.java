package com.example.dashboard.client.repository;

import com.example.dashboard.client.entity.ClientStickyNote;
import com.example.dashboard.client.entity.ClientStickyNoteStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientStickyNoteRepository extends JpaRepository<ClientStickyNote, Long> {
    List<ClientStickyNote> findByClientName(String clientName);
    List<ClientStickyNote> findByStatus(ClientStickyNoteStatus status);
}
