package com.example.taskmanager.dto;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskDtos {

    public record CreateTaskRequest(
            @NotBlank(message = "Title is required")
            @Size(max = 100, message = "Title must be at most 100 characters") String title,
            String description,
            @NotNull(message = "userId is required") Long userId) {}

    public record UpdateTaskRequest(                       // PUT: every field
            @NotBlank(message = "Title is required")
            @Size(max = 100, message = "Title must be at most 100 characters") String title,
            String description,
            @NotNull(message = "Status is required") TaskStatus status,
            @NotNull(message = "userId is required") Long userId) {}

    public record PatchTaskRequest(                        // PATCH: only what changes
            @Size(max = 100, message = "Title must be at most 100 characters") String title,
            String description,
            TaskStatus status) {}

    public record TaskResponse(Long id, String title, String description,
                               TaskStatus status, Long userId, String userName) {
        public static TaskResponse from(Task t) {
            return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(),
                    t.getStatus(), t.getUser().getId(), t.getUser().getName());
        }
    }
}
