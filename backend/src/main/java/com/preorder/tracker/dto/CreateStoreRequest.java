package com.preorder.tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request body for POST /api/stores.
 * Records give you an immutable DTO with constructor, accessors, equals/hashCode/toString in one line.
 */
public record CreateStoreRequest(
        @NotBlank String name,

        @NotBlank String website
) {
}
