package com.example.taskmanager.controller;

import com.example.taskmanager.model.User;
import com.example.taskmanager.dto.TaskDtos.TaskResponse;
import com.example.taskmanager.service.TaskService;
import com.example.taskmanager.dto.UserDtos.*;
import com.example.taskmanager.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final TaskService taskService;

    public UserController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping                                               // GET /api/users
    public List<UserResponse> all() {
        return userService.findAll().stream().map(UserResponse::from).toList();
    }

    @GetMapping("/{id}")                                      // GET /api/users/1
    public UserResponse one(@PathVariable Long id) {
        return UserResponse.from(userService.findById(id));
    }

    @GetMapping("/{id}/tasks")                                // GET /api/users/1/tasks
    public List<TaskResponse> tasksOfUser(@PathVariable Long id) {
        return taskService.search(null, id).stream().map(TaskResponse::from).toList();
    }

    @PostMapping                                              // POST /api/users + JSON body
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest req) {
        User user = userService.create(req);
        return ResponseEntity.created(URI.create("/api/users/" + user.getId()))
                .body(UserResponse.from(user));
    }

    @PutMapping("/{id}")                                      // PUT /api/users/1
    public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserRequest req) {
        return UserResponse.from(userService.update(id, req));
    }

    @DeleteMapping("/{id}")                                   // DELETE /api/users/1
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
