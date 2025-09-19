package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner(User owner);
    List<Task> findByOwnerAndDueDateBetween(User owner, LocalDateTime start, LocalDateTime end);
    List<Task> findByOwnerAndStatus(User owner, Task.Status status);

    // Removed UpdatedAt/CreatedAt queries
    // Instead, use DueDate
    List<Task> findByOwnerAndStatusAndDueDateBetween(User owner, Task.Status status, LocalDateTime start, LocalDateTime end);
}
