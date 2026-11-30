package com.preorder.tracker.service;

import java.math.BigDecimal;
import java.util.List;

import com.preorder.tracker.dto.CreatePaymentRequest;
import com.preorder.tracker.dto.CreatePreorderRequest;
import com.preorder.tracker.dto.PaymentResponse;
import com.preorder.tracker.dto.PreorderResponse;
import com.preorder.tracker.dto.UpdatePreorderRequest;
import com.preorder.tracker.exception.OverpaymentException;
import com.preorder.tracker.exception.ResourceNotFoundException;
import com.preorder.tracker.model.Payment;
import com.preorder.tracker.model.Preorder;
import com.preorder.tracker.model.PreorderStatus;
import com.preorder.tracker.model.Store;
import com.preorder.tracker.repository.PaymentRepository;
import com.preorder.tracker.repository.PreorderRepository;
import com.preorder.tracker.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * All business rules live here (not in controllers, not in entities):
 *  - payment amount must be > 0 (enforced by validation on CreatePaymentRequest)
 *  - a payment can't push total paid above totalPrice  -> OverpaymentException (409)
 *  - when paid == totalPrice, status becomes PAID_OFF
 *  - unknown IDs -> ResourceNotFoundException (404)
 */
// TODO(service-1): @Service
// TODO(service-2): @Transactional(readOnly = true)
//  (Required here: open-in-view is off in application.properties, so lazy associations such as
//  preorder.getStore() only load inside a transaction.)
public class PreorderService {

    private final PreorderRepository preorderRepository;
    private final StoreRepository storeRepository;
    private final PaymentRepository paymentRepository;

    public PreorderService(PreorderRepository preorderRepository,
                           StoreRepository storeRepository,
                           PaymentRepository paymentRepository) {
        this.preorderRepository = preorderRepository;
        this.storeRepository = storeRepository;
        this.paymentRepository = paymentRepository;
    }

    // TODO(service-3): writes -> @Transactional
    public PreorderResponse create(CreatePreorderRequest request) {
        // TODO(service-6):
        //  1. Load the store: storeRepository.findById(request.storeId())
        //         .orElseThrow(() -> new ResourceNotFoundException("Store", request.storeId()))
        //  2. new Preorder(itemName, totalPrice, expectedArrival, store)  (status defaults to PENDING)
        //  3. save it, return toResponse(saved)
        throw new UnsupportedOperationException("TODO: PreorderService.create");
    }

    public List<PreorderResponse> findAll() {
        // TODO(service-7): preorderRepository.findAll() -> map each with toResponse
        //  Interview Q: how many SQL queries does this run for 50 preorders? (N+1, see PreorderRepository)
        throw new UnsupportedOperationException("TODO: PreorderService.findAll");
    }

    public PreorderResponse findById(Long id) {
        // TODO(service-8): toResponse(findPreorderOrThrow(id))
        throw new UnsupportedOperationException("TODO: PreorderService.findById");
    }

    // TODO(service-3): @Transactional
    public PreorderResponse update(Long id, UpdatePreorderRequest request) {
        // TODO(service-9):
        //  1. findPreorderOrThrow(id)
        //  2. call the setters with the request values
        //  3. return toResponse(preorder)
        //  Note: no save() call is needed! The entity is "managed" inside the transaction, so Hibernate's
        //  dirty checking writes the changes at commit. (Good interview talking point.)
        //  Edge case to mention: what if the new totalPrice is LOWER than what's already been paid?
        throw new UnsupportedOperationException("TODO: PreorderService.update");
    }

    // TODO(service-3): @Transactional
    public void delete(Long id) {
        // TODO(service-10): If !preorderRepository.existsById(id), throw ResourceNotFoundException("Preorder", id).
        //  Otherwise deleteById(id). Payments go with it thanks to cascade/orphanRemoval on Preorder.payments.
        throw new UnsupportedOperationException("TODO: PreorderService.delete");
    }

    // TODO(service-3): @Transactional
    public PaymentResponse addPayment(Long preorderId, CreatePaymentRequest request) {
        // TODO(service-11): the core business rule. Write this one yourself.
        //  1. Preorder preorder = findPreorderOrThrow(preorderId)
        //  2. BigDecimal newTotal = calculateAmountPaid(preorder).add(request.amount())
        //  3. If newTotal.compareTo(preorder.getTotalPrice()) > 0, throw new OverpaymentException(
        //         "Payment of X exceeds amount due Y") with real numbers in the message.
        //  4. Payment payment = new Payment(request.amount(), request.paidOn());
        //     preorder.addPayment(payment);
        //     Payment saved = paymentRepository.save(payment);
        //  5. If newTotal.compareTo(totalPrice) == 0, preorder.setStatus(PreorderStatus.PAID_OFF)
        //  6. return PaymentResponse.from(saved)
        //  Interview Q: why compareTo() and not equals() for BigDecimal?
        //  (equals also compares scale: new BigDecimal("10.0").equals(new BigDecimal("10.00")) is false)
        throw new UnsupportedOperationException("TODO: PreorderService.addPayment");
    }

    public List<PaymentResponse> listPayments(Long preorderId) {
        // TODO(service-12):
        //  1. 404 if the preorder doesn't exist (existsById)
        //  2. paymentRepository.findByPreorderIdOrderByPaidOnAsc(preorderId) -> map with PaymentResponse::from
        throw new UnsupportedOperationException("TODO: PreorderService.listPayments");
    }

    /** Package-private so the unit test can call it directly. */
    BigDecimal calculateAmountPaid(Preorder preorder) {
        // TODO(service-13): Sum the payment amounts, starting from BigDecimal.ZERO:
        //  preorder.getPayments().stream().map(Payment::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add)
        throw new UnsupportedOperationException("TODO: PreorderService.calculateAmountPaid");
    }

    private Preorder findPreorderOrThrow(Long id) {
        // TODO(service-14): preorderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Preorder", id))
        throw new UnsupportedOperationException("TODO: PreorderService.findPreorderOrThrow");
    }

    private PreorderResponse toResponse(Preorder preorder) {
        BigDecimal paid = calculateAmountPaid(preorder);
        BigDecimal due = preorder.getTotalPrice().subtract(paid);
        return PreorderResponse.from(preorder, paid, due);
    }
}
