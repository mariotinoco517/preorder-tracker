package com.preorder.tracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

// TODO(entity-1): JPA entity
public class Preorder {

    // TODO(entity-2): generated primary key
    private Long id;

    // TODO(entity-3): NOT NULL column
    private String itemName;

    // TODO(entity-5): NOT NULL, DECIMAL(10,2): @Column(nullable = false, precision = 10, scale = 2)
    //  Interview Q: why BigDecimal and not double? (0.1 + 0.2 != 0.3 in binary floating point)
    private BigDecimal totalPrice;

    private LocalDate expectedArrival;

    // TODO(entity-6): Store the enum's NAME, not its position:
    //  @Enumerated(EnumType.STRING) + @Column(nullable = false)
    //  Interview Q: why is the default (ORDINAL) dangerous? (reordering the enum silently corrupts data)
    private PreorderStatus status = PreorderStatus.PENDING;

    // TODO(entity-7): Many preorders -> one store. This is the OWNING side (the table gets a store_id FK):
    //  @ManyToOne(fetch = FetchType.LAZY, optional = false) + @JoinColumn(name = "store_id", nullable = false)
    //  Interview Q: why LAZY? (@ManyToOne defaults to EAGER and would load the store even when unused)
    private Store store;

    // TODO(entity-8): One preorder -> many payments, inverse side:
    //  @OneToMany(mappedBy = "preorder", cascade = CascadeType.ALL, orphanRemoval = true)
    //  cascade ALL + orphanRemoval: deleting a preorder also deletes its payments.
    private List<Payment> payments = new ArrayList<>();

    protected Preorder() {
    }

    public Preorder(String itemName, BigDecimal totalPrice, LocalDate expectedArrival, Store store) {
        this.itemName = itemName;
        this.totalPrice = totalPrice;
        this.expectedArrival = expectedArrival;
        this.store = store;
    }

    /** Keeps BOTH sides of the bidirectional relationship in sync (JPA only persists the owning side). */
    public void addPayment(Payment payment) {
        payments.add(payment);
        payment.setPreorder(this);
    }

    public Long getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDate getExpectedArrival() {
        return expectedArrival;
    }

    public void setExpectedArrival(LocalDate expectedArrival) {
        this.expectedArrival = expectedArrival;
    }

    public PreorderStatus getStatus() {
        return status;
    }

    public void setStatus(PreorderStatus status) {
        this.status = status;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public List<Payment> getPayments() {
        return payments;
    }
}
