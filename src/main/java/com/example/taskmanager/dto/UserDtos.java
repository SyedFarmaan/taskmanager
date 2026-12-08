package com.example.taskmanager.dto;

import com.example.taskmanager.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserDtos {

    // used for both POST (create) and PUT (update)
    public record UserRequest(
            @NotBlank(message = "Name is required") String name,
            @NotBlank(message = "Email is required")
            @Email(message = "Email must be a valid email address") String email) {}

    public record UserResponse(Long id, String name, String email) {
        public static UserResponse from(User u) {
            return new UserResponse(u.getId(), u.getName(), u.getEmail());
        }
    }
}
