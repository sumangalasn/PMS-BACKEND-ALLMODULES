package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.EventRequest;
import com.example.dashboard.admin.dto.response.EventResponse;
import com.example.dashboard.admin.entity.Event;
import com.example.dashboard.admin.entity.EventStatus;
import com.example.dashboard.admin.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public EventResponse createEvent(EventRequest request) {
        Event event = Event.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .createdBy(request.getCreatedBy())
                .color(request.getColor() != null ? request.getColor() : "blue")
                .location(request.getLocation())
                .status(request.getStatus() != null ? request.getStatus() : EventStatus.UPCOMING)
                .build();

        Event saved = eventRepository.save(event);
        return mapToResponse(saved);
    }

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with ID: " + id));
        return mapToResponse(event);
    }

    public List<EventResponse> getEventsByDate(LocalDate date) {
        return eventRepository.findByStartDate(date)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<EventResponse> getEventsByStatus(String status) {
        EventStatus eventStatus = EventStatus.valueOf(status.toUpperCase());
        return eventRepository.findByStatus(eventStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EventResponse updateEvent(Long id, EventRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setStartDate(request.getStartDate());
        event.setEndDate(request.getEndDate());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setColor(request.getColor());
        event.setLocation(request.getLocation());
        event.setStatus(request.getStatus());

        Event updated = eventRepository.save(event);
        return mapToResponse(updated);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    private EventResponse mapToResponse(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .startDate(event.getStartDate())
                .endDate(event.getEndDate())
                .startTime(event.getStartTime())
                .endTime(event.getEndTime())
                .color(event.getColor())
                .location(event.getLocation())
                .createdBy(event.getCreatedBy())
                .status(event.getStatus())
                .createdAt(event.getCreatedAt())
                .updatedAt(event.getUpdatedAt())
                .build();
    }

}

