package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Event;
import com.example.dashboard.admin.entity.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByStartDateBetween(LocalDate start, LocalDate end);
    List<Event> findByStatus(EventStatus status);
    List<Event> findByStartDate(LocalDate date);

}
