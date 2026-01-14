package com.example.PhonaThon.exception;

public class ProblemAlreadyExistsException extends RuntimeException {
    public ProblemAlreadyExistsException(String message) {
        super(message);
    }
}