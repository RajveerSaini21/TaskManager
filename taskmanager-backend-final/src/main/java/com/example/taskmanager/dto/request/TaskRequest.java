package com.example.taskmanager.dto.request;

import com.example.taskmanager.model.Task;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private Task.Status status;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") // include seconds
    private LocalDateTime dueDate;

    private String priority;      // Low, Medium, High, Urgent
    private String category;      // Work, Personal, Health, Learning, Shopping, Finance, Other
    private Integer estimateHours; // estimated hours for the task
}
