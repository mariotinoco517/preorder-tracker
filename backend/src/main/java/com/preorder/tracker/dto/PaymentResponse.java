package com.preorder.tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.preorder.tracker.model.Payment;

public record PaymentResponse(Long id, BigDecimal amount, LocalDate paidOn) {

    public static PaymentResponse from(Payment payment) {
        return new PaymentResponse(payment.getId(), payment.getAmount(), payment.getPaidOn());
    }
}
