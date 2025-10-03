// src/main/java/com/example/taskmanager/validation/NoteValidator.java
package com.example.taskmanager.validation;

import com.example.taskmanager.dto.request.NoteRequest;
import com.example.taskmanager.exception.ValidationException;

public class NoteValidator {

    public static void validate(NoteRequest request) {
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new ValidationException("Note title cannot be empty");
        }
    }
}
