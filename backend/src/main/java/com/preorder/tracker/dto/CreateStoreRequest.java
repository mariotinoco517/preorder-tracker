package com.preorder.tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request body for POST /api/stores.
 * Records give you an immutable DTO with constructor, accessors, equals/hashCode/toString in one line.
 */
public record CreateStoreRequest(
        // TODO(validation-1): Reject null, "" and "   ": @NotBlank (optionally with message = "...")
        String name,

        // TODO(validation-2, optional): Limit length: @Size(max = 255)
        String website
) {
}
