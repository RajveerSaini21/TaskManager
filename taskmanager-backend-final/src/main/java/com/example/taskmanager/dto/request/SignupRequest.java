package com.example.taskmanager.dto.request;

//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SignupRequest {
//    @Size(min = 3, max = 50)
    private String username;

    private String email;

//    @Size(min = 6, max = 120)
    private String password;
}

//Entities and DTO