package com.preorder.tracker.repository;

import java.util.List;

import com.preorder.tracker.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

// TODO(repo-1): Extend JpaRepository<Payment, Long>
public interface PaymentRepository {

    // TODO(repo-2): Declare a DERIVED QUERY. Spring Data parses the method name and writes the query for you:
    //   List<Payment> findByPreorderIdOrderByPaidOnAsc(Long preorderId);
    //  i.e. "findBy" + property path preorder.id + "OrderBy" paidOn ascending.
}
