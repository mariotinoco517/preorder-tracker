package com.preorder.tracker.exception;

/**
 * Thrown by the service when an ID doesn't exist. GlobalExceptionHandler turns it into a 404.
 * Unchecked (RuntimeException) so it doesn't pollute every method signature, and so @Transactional
 * rolls back automatically (by default it rolls back on unchecked exceptions only).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, Long id) {
        super(resource + " with id " + id + " not found");
    }
}
