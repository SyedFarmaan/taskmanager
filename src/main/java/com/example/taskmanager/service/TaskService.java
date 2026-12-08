package com.example.taskmanager.service;

import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.dto.TaskDtos.*;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.model.TaskStatus;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository taskRepo, UserRepository userRepo) {   // constructor injection
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    // search by status and/or user. Both are optional: null means "don't filter on it"
    public List<Task> search(TaskStatus status, Long userId) {
        if (userId != null) findUser(userId);           // 404 if that user doesn't exist
        return taskRepo.findAll().stream()
                .filter(t -> status == null || t.getStatus() == status)
                .filter(t -> userId == null || t.getUser().getId().equals(userId))
                .toList();
    }

    public Task findById(Long id) {
        return taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));
    }

    public Task create(CreateTaskRequest req) {
        User user = findUser(req.userId());
        return taskRepo.save(req.title(), req.description(), user);
    }

    public Task replace(Long id, UpdateTaskRequest req) {     // PUT: overwrite everything
        Task task = findById(id);
        task.setTitle(req.title());
        task.setDescription(req.description());
        task.setStatus(req.status());
        task.setUser(findUser(req.userId()));
        return task;
    }

    public Task patch(Long id, PatchTaskRequest req) {        // PATCH: only what was sent
        Task task = findById(id);
        if (req.title() != null) task.setTitle(req.title());
        if (req.description() != null) task.setDescription(req.description());
        if (req.status() != null) task.setStatus(req.status());
        return task;
    }

    public void delete(Long id) {
        findById(id);                                     // 404 if it doesn't exist
        taskRepo.deleteById(id);
    }

    private User findUser(Long userId) {
        return userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));
    }
}
