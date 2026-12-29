package com.retail.backend.exception;

/**
 * Thrown when a requested resource (e.g., Product by ID) does not exist.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
