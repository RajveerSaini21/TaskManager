//package com.example.taskmanager.dto.request;
//
//import com.fasterxml.jackson.annotation.JsonFormat;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
//public class EventRequest {
//    private String title;
//    private String description;
//
//    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
//    private LocalDateTime eventDateTime;
//}


package com.example.taskmanager.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EventRequest {
    private String title;
    private String description;
    private String location;
    private Integer reminderMinutes;
    private String category;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime eventDateTime;
}