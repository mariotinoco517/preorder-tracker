package com.preorder.tracker.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate paidOn;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "preorder_id", nullable = false)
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
