package com.example.taskmanager.service;

import com.example.taskmanager.exception.ConflictException;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.dto.UserDtos.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepo;
    private final TaskRepository taskRepo;

    public UserService(UserRepository userRepo, TaskRepository taskRepo) {   // constructor injection
        this.userRepo = userRepo;
        this.taskRepo = taskRepo;
    }

    public List<User> findAll() {
        return userRepo.findAll();
    }

    public User findById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    public User create(UserRequest req) {
        if (userRepo.existsByEmail(req.email())) {
            throw new ConflictException("Email " + req.email() + " is already used");
        }
        return userRepo.save(req.name(), req.email());
    }

    public User update(Long id, UserRequest req) {
        User user = findById(id);
        boolean emailChanged = !user.getEmail().equalsIgnoreCase(req.email());
        if (emailChanged && userRepo.existsByEmail(req.email())) {
            throw new ConflictException("Email " + req.email() + " is already used");
        }
        user.setName(req.name());
        user.setEmail(req.email());
        return user;
    }

    public void delete(Long id) {
        findById(id);                                   // 404 if the user doesn't exist
        if (taskRepo.existsByUserId(id)) {
            throw new ConflictException("User " + id + " still has tasks. Delete or reassign them first");
        }
        userRepo.deleteById(id);
    }
}
