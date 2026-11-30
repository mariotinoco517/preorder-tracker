package com.preorder.tracker.dto;

import com.preorder.tracker.model.Store;

/** What the API returns for a store. It never exposes the entity itself. */
public record StoreResponse(Long id, String name, String website) {

    public static StoreResponse from(Store store) {
        return new StoreResponse(store.getId(), store.getName(), store.getWebsite());
    }
}
