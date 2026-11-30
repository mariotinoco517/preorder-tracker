package com.preorder.tracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// TODO(entity-1): JPA entity
public class Payment {

    // TODO(entity-2): generated primary key
    private Long id;

    // TODO(entity-5): NOT NULL, DECIMAL(10,2)
    private BigDecimal amount;

    // TODO(entity-3): NOT NULL column
    private LocalDate paidOn;

    // TODO(entity-7): Many payments -> one preorder. OWNING side (preorder_id FK), LAZY, not optional.
    private Preorder preorder;

    protected Payment() {
    }

    public Payment(BigDecimal amount, LocalDate paidOn) {
        this.amount = amount;
        this.paidOn = paidOn;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getPaidOn() {
        return paidOn;
    }

    public Preorder getPreorder() {
        return preorder;
    }

    /** Package-private: only Preorder.addPayment should set this, so both sides stay in sync. */
    void setPreorder(Preorder preorder) {
        this.preorder = preorder;
    }
}
