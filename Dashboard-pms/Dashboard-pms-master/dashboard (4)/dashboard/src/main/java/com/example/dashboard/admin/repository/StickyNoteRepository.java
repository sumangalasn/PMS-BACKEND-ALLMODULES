package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.StickyNote;
import com.example.dashboard.admin.entity.NoteStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StickyNoteRepository extends JpaRepository<StickyNote, Long> {
    List<StickyNote> findByCreatedBy(String createdBy);
    List<StickyNote> findByStatus(NoteStatus status);
}
