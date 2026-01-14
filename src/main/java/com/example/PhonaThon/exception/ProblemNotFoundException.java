package com.example.PhonaThon.exception;

public class ProblemNotFoundException extends RuntimeException  {
    public ProblemNotFoundException(String message) {
        super(message);
    }
}
