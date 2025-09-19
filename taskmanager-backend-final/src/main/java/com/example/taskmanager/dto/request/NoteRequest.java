package com.example.taskmanager.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoteRequest {
    private String title;
    private String content;
    private String category;
    private boolean pinned; // add this field
}
