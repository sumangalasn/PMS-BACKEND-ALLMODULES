package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Notice;
import com.example.dashboard.admin.entity.NoticeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
    List<Notice> findByStatus(NoticeStatus status);
    List<Notice> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
}
