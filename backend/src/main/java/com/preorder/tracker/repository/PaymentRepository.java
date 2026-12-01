package com.preorder.tracker.repository;

import java.util.List;

import com.preorder.tracker.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByPreorderIdOrderByPaidOnAsc(Long preorderId);
}
