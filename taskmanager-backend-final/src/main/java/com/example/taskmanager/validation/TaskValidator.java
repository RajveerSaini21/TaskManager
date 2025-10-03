// src/main/java/com/example/taskmanager/validation/TaskValidator.java
package com.example.taskmanager.validation;

import com.example.taskmanager.dto.request.TaskRequest;
import com.example.taskmanager.exception.ValidationException;

import java.time.LocalDateTime;

public class TaskValidator {

    public static void validate(TaskRequest request) {
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new ValidationException("Task title cannot be empty");
        }
        if (request.getDescription() != null && request.getDescription().length() > 500) {
            throw new ValidationException("Task description cannot exceed 500 characters");
        }
        if (request.getDueDate() != null && request.getDueDate().isBefore(LocalDateTime.now())) {
            throw new ValidationException("Due date must be in the future");
        }
        if (request.getEstimateHours() != null && request.getEstimateHours() < 0) {
            throw new ValidationException("Estimate hours must be positive");
        }
    }
}
