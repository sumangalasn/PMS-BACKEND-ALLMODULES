package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.TaskRequest;
import com.example.dashboard.admin.dto.response.TaskResponse;
import com.example.dashboard.admin.entity.Task;
import com.example.dashboard.admin.entity.TaskStatus;
import com.example.dashboard.admin.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    public TaskResponse addTask(TaskRequest request) {
        validateTaskRequest(request);

        Task task = Task.builder()
                .title(request.getTitle().trim())
                .projectName(request.getProjectName().trim())
                .taskName(request.getTaskName().trim())
                .assignee(request.getAssignee().trim())
                .startDate(request.getStartDate() != null ? request.getStartDate() : LocalDate.now())
                .dueDate(request.getDueDate())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.INCOMPLETE)
                .description(request.getDescription().trim())
                .build();

        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<TaskResponse> getTasksByDateRange(LocalDate startDate, LocalDate endDate) {
        return taskRepository.findByDueDateBetween(startDate, endDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<TaskResponse> getTasksByEmployee(String name) {
        return taskRepository.findAll()
                .stream()
                .filter(task -> task.getAssignee() != null && task.getAssignee().equalsIgnoreCase(name))
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public TaskResponse updateTask(Long id, TaskRequest request) {
        validateTaskRequest(request);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));

        task.setTitle(request.getTitle().trim());
        task.setProjectName(request.getProjectName().trim());
        task.setTaskName(request.getTaskName().trim());
        task.setAssignee(request.getAssignee().trim());
        task.setStartDate(request.getStartDate() != null ? request.getStartDate() : task.getStartDate());
        task.setDueDate(request.getDueDate());
        task.setStatus(request.getStatus() != null ? request.getStatus() : task.getStatus());
        task.setDescription(request.getDescription().trim());

        Task updated = taskRepository.save(task);
        return mapToResponse(updated);
    }

    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found with ID: " + id);
        }
        taskRepository.deleteById(id);
    }
    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .projectName(task.getProjectName())
                .taskName(task.getTaskName())
                .assignee(task.getAssignee())
                .startDate(task.getStartDate())
                .dueDate(task.getDueDate())
                .status(task.getStatus())
                .description(task.getDescription())
                .build();
    }
    private void validateTaskRequest(TaskRequest request) {
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title cannot be null or blank");
        }
        if (request.getProjectName() == null || request.getProjectName().isBlank()) {
            throw new IllegalArgumentException("Project name cannot be null or blank");
        }
        if (request.getTaskName() == null || request.getTaskName().isBlank()) {
            throw new IllegalArgumentException("Task name cannot be null or blank");
        }
        if (request.getAssignee() == null || request.getAssignee().isBlank()) {
            throw new IllegalArgumentException("Assignee cannot be null or blank");
        }
        if (request.getDueDate() == null) {
            throw new IllegalArgumentException("Due date cannot be null");
        }
        if (request.getDescription() == null || request.getDescription().isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank");
        }
    }
}
