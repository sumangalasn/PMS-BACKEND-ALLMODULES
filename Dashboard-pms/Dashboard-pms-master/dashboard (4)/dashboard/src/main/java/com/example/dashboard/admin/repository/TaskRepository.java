package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Task;
import com.example.dashboard.admin.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByProjectName(String projectName);

    List<Task> findByDueDateBetween(LocalDate startDate, LocalDate endDate);
}
