package com.preorder.tracker.dto;

import java.time.Instant;
import java.util.Map;

/**
 * The ONE error shape every failing endpoint returns (404, 400, 409 ...).
 * fieldErrors is only filled in for validation failures, e.g. {"itemName": "must not be blank"}.
 */
public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
}
