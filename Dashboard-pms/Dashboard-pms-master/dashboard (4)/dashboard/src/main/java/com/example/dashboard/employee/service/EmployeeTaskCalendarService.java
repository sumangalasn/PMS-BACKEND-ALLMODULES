package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeTaskCalendarRequest;
import com.example.dashboard.employee.dto.response.EmployeeTaskCalendarResponse;
import com.example.dashboard.employee.entity.EmployeeTaskCalendar;
import com.example.dashboard.employee.entity.EmployeeTaskCalendarStatus;
import com.example.dashboard.employee.repository.EmployeeTaskCalendarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeTaskCalendarService {

    private final EmployeeTaskCalendarRepository repository;

    // ✅ Create task
    public EmployeeTaskCalendarResponse createTask(EmployeeTaskCalendarRequest request) {
        EmployeeTaskCalendar task = EmployeeTaskCalendar.builder()
                .employeeId(request.getEmployeeId())
                .taskName(request.getTaskName())
                .description(request.getDescription())
                .dueDate(request.getDueDate())
                .status(request.getStatus() != null ? request.getStatus() : EmployeeTaskCalendarStatus.NOT_STARTED)
                .build();

        EmployeeTaskCalendar saved = repository.save(task);
        return toResponse(saved);
    }

    // ✅ Get all tasks
    public List<EmployeeTaskCalendarResponse> getAllTasks() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get task by ID
    public EmployeeTaskCalendarResponse getTaskById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));
    }

    // ✅ Get tasks by employee
    public List<EmployeeTaskCalendarResponse> getTasksByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get tasks by date
    public List<EmployeeTaskCalendarResponse> getTasksByDate(LocalDate date) {
        return repository.findByDueDate(date)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get tasks by status
    public List<EmployeeTaskCalendarResponse> getTasksByStatus(EmployeeTaskCalendarStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update task
    public EmployeeTaskCalendarResponse updateTask(Long id, EmployeeTaskCalendarRequest request) {
        EmployeeTaskCalendar existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));

        existing.setTaskName(request.getTaskName());
        existing.setDescription(request.getDescription());
        existing.setDueDate(request.getDueDate());
        existing.setStatus(request.getStatus());

        EmployeeTaskCalendar updated = repository.save(existing);
        return toResponse(updated);
    }

    // ✅ Delete task
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    // ✅ Convert entity to response DTO
    private EmployeeTaskCalendarResponse toResponse(EmployeeTaskCalendar task) {
        return EmployeeTaskCalendarResponse.builder()
                .id(task.getId())
                .employeeId(task.getEmployeeId())
                .taskName(task.getTaskName())
                .description(task.getDescription())
                .dueDate(task.getDueDate())
                .status(task.getStatus())
                .build();
    }
}
