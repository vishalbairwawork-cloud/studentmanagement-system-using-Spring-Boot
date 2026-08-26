package com.cwm.studentmanagement.exception;

/**
 * Thrown when a requested database resource cannot be found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}