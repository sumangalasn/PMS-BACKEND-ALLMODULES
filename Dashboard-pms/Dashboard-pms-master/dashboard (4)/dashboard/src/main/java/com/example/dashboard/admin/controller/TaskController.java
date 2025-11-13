package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.TaskRequest;
import com.example.dashboard.admin.dto.response.TaskResponse;
import com.example.dashboard.admin.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    @PostMapping
    public ResponseEntity<TaskResponse> addTask(@RequestBody TaskRequest request) {
        // ✅ fixed: changed createTask() to addTask()
        return ResponseEntity.ok(taskService.addTask(request));
    }
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }
    @GetMapping("/calendar")
    public ResponseEntity<List<TaskResponse>> getTasksByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(taskService.getTasksByDateRange(startDate, endDate));
    }
    @GetMapping("/employee/{name}")
    public ResponseEntity<List<TaskResponse>> getTasksByEmployee(@PathVariable String name) {
        return ResponseEntity.ok(taskService.getTasksByEmployee(name));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }
}
