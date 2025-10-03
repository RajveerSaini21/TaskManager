
package com.example.taskmanager.validation;

import com.example.taskmanager.dto.request.LoginRequest;
import com.example.taskmanager.dto.request.SignupRequest;
import com.example.taskmanager.exception.ValidationException;

public class AuthValidator {

    public static void validateLogin(LoginRequest request) {
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new ValidationException("Username cannot be empty");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new ValidationException("Password cannot be empty");
        }
    }

    public static void validateSignup(SignupRequest request) {
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new ValidationException("Username cannot be empty");
        }
        if (request.getUsername().length() < 3 || request.getUsername().length() > 50) {
            throw new ValidationException("Username must be between 3 and 50 characters");
        }

        if (request.getEmail() == null || !request.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("Invalid email address");
        }

        if (request.getPassword() == null || request.getPassword().length() < 6) {
            throw new ValidationException("Password must be at least 6 characters");
        }
        if (request.getPassword().length() > 120) {
            throw new ValidationException("Password cannot exceed 120 characters");
        }
    }
}
