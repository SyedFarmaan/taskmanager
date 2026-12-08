package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.dto.TaskDtos.*;
import com.example.taskmanager.service.TaskService;
import com.example.taskmanager.model.TaskStatus;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) { this.service = service; }

    @GetMapping                          // GET /api/tasks?status=TODO&userId=1  (both optional)
    public List<TaskResponse> search(@RequestParam(required = false) TaskStatus status,
                                     @RequestParam(required = false) Long userId) {
        return service.search(status, userId).stream().map(TaskResponse::from).toList();
    }

    @GetMapping("/{id}")                 // GET /api/tasks/1
    public TaskResponse one(@PathVariable Long id) {
        return TaskResponse.from(service.findById(id));
    }

    @PostMapping                         // POST /api/tasks + JSON body
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody CreateTaskRequest req) {
        Task task = service.create(req);
        return ResponseEntity.created(URI.create("/api/tasks/" + task.getId()))
                .body(TaskResponse.from(task));
    }

    @PutMapping("/{id}")                 // PUT: send the WHOLE task
    public TaskResponse replace(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequest req) {
        return TaskResponse.from(service.replace(id, req));
    }

    @PatchMapping("/{id}")               // PATCH: send only the changes, e.g. {"status":"DONE"}
    public TaskResponse patch(@PathVariable Long id, @Valid @RequestBody PatchTaskRequest req) {
        return TaskResponse.from(service.patch(id, req));
    }

    @DeleteMapping("/{id}")              // DELETE: 204 No Content
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
