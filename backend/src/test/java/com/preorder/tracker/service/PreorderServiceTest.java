package com.preorder.tracker.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import com.preorder.tracker.dto.CreatePaymentRequest;
import com.preorder.tracker.exception.OverpaymentException;
import com.preorder.tracker.exception.ResourceNotFoundException;
import com.preorder.tracker.model.Payment;
import com.preorder.tracker.model.Preorder;
import com.preorder.tracker.model.PreorderStatus;
import com.preorder.tracker.model.Store;
import com.preorder.tracker.repository.PaymentRepository;
import com.preorder.tracker.repository.PreorderRepository;
import com.preorder.tracker.repository.StoreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

/**
 * UNIT test: no Spring context, no database. Plain JUnit 5 + Mockito, so it runs in milliseconds.
 * The repositories are mocks: you decide what they return, and verify what was called.
 *
 * Remove each @Disabled once you've written the test.
 */
// TODO(test-1): Let Mockito initialize @Mock / @InjectMocks fields: @ExtendWith(MockitoExtension.class)
class PreorderServiceTest {

    // TODO(test-2): @Mock on each of the three repositories
    private PreorderRepository preorderRepository;
    private StoreRepository storeRepository;
    private PaymentRepository paymentRepository;

    // TODO(test-3): @InjectMocks builds a real PreorderService and passes the mocks into its constructor
    private PreorderService preorderService;

    private Preorder preorder;

    @BeforeEach
    void setUp() {
        Store store = new Store("BigBadToyStore", "https://www.bigbadtoystore.com");
        preorder = new Preorder("Test Figure", new BigDecimal("100.00"), LocalDate.now().plusMonths(3), store);
        // id has no setter (the DB generates it), so tests set it by reflection with Spring's helper:
        ReflectionTestUtils.setField(preorder, "id", 1L);
    }

    @Test
    @Disabled("TODO(test-4)")
    void calculateAmountPaid_sumsAllPayments() {
        // given: two payments on the preorder
        //   preorder.addPayment(new Payment(new BigDecimal("30.00"), LocalDate.now()));
        //   preorder.addPayment(new Payment(new BigDecimal("20.50"), LocalDate.now()));
        // when:  BigDecimal paid = preorderService.calculateAmountPaid(preorder);
        // then:  assertThat(paid).isEqualByComparingTo("50.50");
        //        (isEqualByComparingTo uses compareTo, so scale doesn't matter)
    }

    @Test
    @Disabled("TODO(test-5)")
    void addPayment_throwsWhenPaymentExceedsAmountDue() {
        // given: when(preorderRepository.findById(1L)).thenReturn(Optional.of(preorder));
        //        a request for 150.00 on a 100.00 preorder
        // when/then: assertThatThrownBy(() -> preorderService.addPayment(1L, request))
        //                .isInstanceOf(OverpaymentException.class);
        // and:   verify(paymentRepository, never()).save(any());   // nothing was saved
    }

    @Test
    @Disabled("TODO(test-6)")
    void addPayment_setsStatusToPaidOffWhenFullyPaid() {
        // given: findById returns the preorder, and save returns its argument:
        //   when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));
        // when:  addPayment(1L, new CreatePaymentRequest(new BigDecimal("100.00"), LocalDate.now()))
        // then:  assertThat(preorder.getStatus()).isEqualTo(PreorderStatus.PAID_OFF);
    }

    @Test
    @Disabled("TODO(test-7)")
    void findById_throwsNotFoundForUnknownId() {
        // given: when(preorderRepository.findById(99L)).thenReturn(Optional.empty());
        // then:  assertThatThrownBy(...).isInstanceOf(ResourceNotFoundException.class)
        //            .hasMessageContaining("99");
    }
}
