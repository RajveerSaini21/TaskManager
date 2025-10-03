// src/main/java/com/example/taskmanager/validation/EventValidator.java
package com.example.taskmanager.validation;

import com.example.taskmanager.dto.request.EventRequest;
import com.example.taskmanager.exception.ValidationException;

import java.time.LocalDateTime;

public class EventValidator {

    public static void validate(EventRequest request) {
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new ValidationException("Event title cannot be empty");
        }
        if (request.getEventDateTime() != null && request.getEventDateTime().isBefore(LocalDateTime.now())) {
            throw new ValidationException("Event date must be in the future");
        }
        if (request.getReminderMinutes() != null && request.getReminderMinutes() < 1) {
            throw new ValidationException("Reminder must be at least 1 minute");
        }
    }
}
