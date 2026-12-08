package com.example.taskmanager.model;

public class Task {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private User user;              // many tasks -> one user (many-to-one)

    public Task(Long id, String title, String description, User user) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.user = user;
        this.status = TaskStatus.TODO;   // every new task starts as TODO


    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public User getUser() { return user; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public void setUser(User user) { this.user = user; }
}
