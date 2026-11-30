package com.preorder.tracker.exception;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import com.preorder.tracker.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Centralized error handling: controllers and services just throw, and this class turns
 * exceptions into HTTP responses with one consistent JSON body.
 */
// TODO(errors-1): Make this apply to every controller and write the return value as JSON: @RestControllerAdvice
public class GlobalExceptionHandler {

    // TODO(errors-2): Register this method for ResourceNotFoundException: @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), request, null);
    }

    // TODO(errors-3): Register for OverpaymentException. Interview Q: why 409 and not 400?
    //  (The request is well-formed but conflicts with the resource's current state.)
    public ResponseEntity<ErrorResponse> handleOverpayment(OverpaymentException ex, HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), request, null);
    }

    // TODO(errors-4): Register for MethodArgumentNotValidException, which Spring throws when an @Valid @RequestBody fails.
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        // TODO(errors-5): Loop over ex.getBindingResult().getFieldErrors() and put
        //  fieldError.getField() -> fieldError.getDefaultMessage() into fieldErrors.
        return build(HttpStatus.BAD_REQUEST, "Validation failed", request, fieldErrors);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message,
                                                HttpServletRequest request, Map<String, String> fieldErrors) {
        ErrorResponse body = new ErrorResponse(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI(),
                fieldErrors);
        return ResponseEntity.status(status).body(body);
    }
}
