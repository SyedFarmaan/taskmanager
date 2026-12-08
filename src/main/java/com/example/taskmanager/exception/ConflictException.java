package com.example.taskmanager.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);                                       // e.g. "Email asha@x.com is already used"
    }
}
