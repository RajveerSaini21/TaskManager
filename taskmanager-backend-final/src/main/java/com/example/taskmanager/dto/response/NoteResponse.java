package com.example.taskmanager.dto.response;

import java.time.LocalDateTime;

// Using record (Java 16+) for immutable DTO
public record NoteResponse(
        Long id,
        String title,
        String content,
        String category,
        boolean pinned,
        LocalDateTime createdAt,
        String ownerUsername
) {}
