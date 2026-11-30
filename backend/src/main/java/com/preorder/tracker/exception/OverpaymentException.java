package com.preorder.tracker.exception;

/** Thrown when a payment would push the total paid above the preorder's price. Mapped to 409 Conflict. */
public class OverpaymentException extends RuntimeException {

    public OverpaymentException(String message) {
        super(message);
    }
}
