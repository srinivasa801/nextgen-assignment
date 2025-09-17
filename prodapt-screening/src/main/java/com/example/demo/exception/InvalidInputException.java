package com.example.demo.exception;


/**
 * Exception thrown when the input string for /remove endpoint
 * is invalid (e.g., too short).
 */
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}