package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Request body for POST /api/preorders. */
public record CreatePreorderRequest(
        @NotBlank String itemName,

        @NotNull @Positive BigDecimal totalPrice,

        LocalDate expectedArrival,

        @NotNull Long storeId
) {
}
