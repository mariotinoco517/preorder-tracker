package com.preorder.tracker.service;

import com.preorder.tracker.dto.*;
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

import java.math.BigDecimal;
import java.util.List;

/**
 * All business rules live here (not in controllers, not in entities):
 * - payment amount must be > 0 (enforced by validation on CreatePaymentRequest)
 * - a payment can't push total paid above totalPrice  -> OverpaymentException (409)
 * - when paid == totalPrice, status becomes PAID_OFF
 * - unknown IDs -> ResourceNotFoundException (404)
 */
@Service
@Transactional(readOnly = true)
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

    @Transactional
    public PreorderResponse create(CreatePreorderRequest request) {
        Store store = storeRepository.findById(request.storeId()).orElseThrow(() -> new ResourceNotFoundException("Store", request.storeId()));
        Preorder preorder = new Preorder(request.itemName(), request.totalPrice(), request.expectedArrival(), store);
        preorderRepository.save(preorder);
        return toResponse(preorder);
    }

    public List<PreorderResponse> findAll() {
        List<Preorder> preorders = preorderRepository.findAll();
        return preorders.stream().map(this::toResponse).toList();
    }

    public PreorderResponse findById(Long id) {
        return toResponse(findPreorderOrThrow(id));
    }

    @Transactional
    public PreorderResponse update(Long id, UpdatePreorderRequest request) {
        Preorder preorder = findPreorderOrThrow(id);
        preorder.setItemName(request.itemName());
        preorder.setTotalPrice(request.totalPrice());
        preorder.setExpectedArrival(request.expectedArrival());
        preorder.setStatus(request.status());
        return toResponse(preorder);
    }

    @Transactional
    public void delete(Long id) {
        if (!preorderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Preorder", id);
        }
        preorderRepository.deleteById(id);
    }

    @Transactional
    public PaymentResponse addPayment(Long preorderId, CreatePaymentRequest request) {
        Preorder preorder = findPreorderOrThrow(preorderId);
        BigDecimal newPaidPrice = calculateAmountPaid(preorder).add(request.amount());

        if (newPaidPrice.compareTo(preorder.getTotalPrice()) > 0) {
            throw new OverpaymentException("New paid price exceeds total price");
        } else if (newPaidPrice.compareTo(preorder.getTotalPrice()) == 0) {
            preorder.setStatus(PreorderStatus.PAID_OFF);
        }

        Payment payment = new Payment(request.amount(), request.paidOn());
        preorder.addPayment(payment);
        return PaymentResponse.from(paymentRepository.save(payment));
    }

    public List<PaymentResponse> listPayments(Long preorderId) {
        if (!preorderRepository.existsById(preorderId)) {
            throw new ResourceNotFoundException("Preorder", preorderId);
        }
        List<Payment> payments = paymentRepository.findByPreorderIdOrderByPaidOnAsc(preorderId);
        return payments.stream().map(PaymentResponse::from).toList();
    }

    /**
     * Package-private so the unit test can call it directly.
     */
    BigDecimal calculateAmountPaid(Preorder preorder) {
        return preorder.getPayments().stream().map(Payment::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Preorder findPreorderOrThrow(Long id) {
        return preorderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Preorder", id));
    }

    private PreorderResponse toResponse(Preorder preorder) {
        BigDecimal paid = calculateAmountPaid(preorder);
        BigDecimal due = preorder.getTotalPrice().subtract(paid);
        return PreorderResponse.from(preorder, paid, due);
    }
}
