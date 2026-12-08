package com.example.taskmanager.repository;

import com.example.taskmanager.model.User;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class UserRepository {
    private final Map<Long, User> store = new HashMap<>();
    private long nextId = 1;

    public List<User> findAll() { return new ArrayList<>(store.values()); }

    public Optional<User> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    public boolean existsByEmail(String email) {
        return store.values().stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public User save(String name, String email) {
        User user = new User(nextId++, name, email);
        store.put(user.getId(), user);
        return user;
    }

    public void deleteById(Long id) { store.remove(id); }
}
