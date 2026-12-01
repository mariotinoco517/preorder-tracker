package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

/** Request body for POST /api/preorders/{id}/payments. */
public record CreatePaymentRequest(
        @NotNull @Positive BigDecimal amount,

        @NotNull @PastOrPresent LocalDate paidOn
) {
}
