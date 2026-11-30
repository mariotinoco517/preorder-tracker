package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.preorder.tracker.model.PreorderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Request body for PUT /api/preorders/{id}. PUT replaces the editable fields, so they're all required.
 * The store can't be changed after creation (a design choice you can defend).
 */
public record UpdatePreorderRequest(
        // TODO(validation-1): @NotBlank
        String itemName,

        // TODO(validation-3): @NotNull @Positive
        BigDecimal totalPrice,

        LocalDate expectedArrival,

        // TODO(validation-4): @NotNull. Lets the user mark a preorder ARRIVED or CANCELLED.
        PreorderStatus status
) {
}
