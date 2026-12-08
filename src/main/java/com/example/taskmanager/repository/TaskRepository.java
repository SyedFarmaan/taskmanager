package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class TaskRepository {
    private final Map<Long, Task> store = new HashMap<>();
    private long nextId = 1;

    public List<Task> findAll() { return new ArrayList<>(store.values()); }

    public Optional<Task> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    public boolean existsByUserId(Long userId) {
        return store.values().stream().anyMatch(t -> t.getUser().getId().equals(userId));
    }

    public Task save(String title, String description, User user) {
        Task task = new Task(nextId++, title, description, user);
        store.put(task.getId(), task);
        return task;
    }

    public void deleteById(Long id) { store.remove(id); }
}
