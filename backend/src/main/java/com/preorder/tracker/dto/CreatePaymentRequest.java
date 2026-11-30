package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

/** Request body for POST /api/preorders/{id}/payments. */
public record CreatePaymentRequest(
        // TODO(validation-3): Business rule "payment must be > 0": @NotNull @Positive
        BigDecimal amount,

        // TODO(validation-5): @NotNull @PastOrPresent (you can't log a payment in the future)
        LocalDate paidOn
) {
}
