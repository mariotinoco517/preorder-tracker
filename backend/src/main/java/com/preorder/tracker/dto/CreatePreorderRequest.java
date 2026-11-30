package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Request body for POST /api/preorders. */
public record CreatePreorderRequest(
        // TODO(validation-1): @NotBlank
        String itemName,

        // TODO(validation-3): Required and > 0: @NotNull @Positive
        //  Interview Q: why @NotNull as well? (@Positive treats null as valid; most constraints do)
        BigDecimal totalPrice,

        // Optional: some stores don't announce a date yet.
        LocalDate expectedArrival,

        // TODO(validation-4): @NotNull
        Long storeId
) {
}
