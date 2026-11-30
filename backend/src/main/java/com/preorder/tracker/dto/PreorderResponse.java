package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.preorder.tracker.model.Preorder;
import com.preorder.tracker.model.PreorderStatus;

/**
 * What the API returns for a preorder. amountPaid / amountDue are COMPUTED by the service
 * from the payment rows. They aren't columns in the database.
 */
public record PreorderResponse(
        Long id,
        String itemName,
        Long storeId,
        String storeName,
        BigDecimal totalPrice,
        BigDecimal amountPaid,
        BigDecimal amountDue,
        LocalDate expectedArrival,
        PreorderStatus status
) {

    /** Must be called inside a transaction: preorder.getStore() is a LAZY association. */
    public static PreorderResponse from(Preorder preorder, BigDecimal amountPaid, BigDecimal amountDue) {
        return new PreorderResponse(
                preorder.getId(),
                preorder.getItemName(),
                preorder.getStore().getId(),
                preorder.getStore().getName(),
                preorder.getTotalPrice(),
                amountPaid,
                amountDue,
                preorder.getExpectedArrival(),
                preorder.getStatus());
    }
}
