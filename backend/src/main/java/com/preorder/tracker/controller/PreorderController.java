package com.preorder.tracker.controller;

import java.util.List;

import com.preorder.tracker.dto.CreatePaymentRequest;
import com.preorder.tracker.dto.CreatePreorderRequest;
import com.preorder.tracker.dto.PaymentResponse;
import com.preorder.tracker.dto.PreorderResponse;
import com.preorder.tracker.dto.UpdatePreorderRequest;
import com.preorder.tracker.service.PreorderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/preorders")
public class PreorderController {

    private final PreorderService preorderService;

    public PreorderController(PreorderService preorderService) {
        this.preorderService = preorderService;
    }

    @PostMapping
    public ResponseEntity<PreorderResponse> create(@Valid @RequestBody CreatePreorderRequest request) {
        PreorderResponse created = preorderService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<PreorderResponse> findAll() {
        return preorderService.findAll();
    }

    @GetMapping("/{id}")
    public PreorderResponse findById(@PathVariable Long id) {
        return preorderService.findById(id);
    }

    @PutMapping("/{id}")
    public PreorderResponse update(@PathVariable Long id, @Valid @RequestBody UpdatePreorderRequest request) {
        return preorderService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        preorderService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/payments")
    public ResponseEntity<PaymentResponse> addPayment(@PathVariable Long id, @Valid @RequestBody CreatePaymentRequest request) {
        PaymentResponse response = preorderService.addPayment(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // TODO(controller-10): GET /api/preorders/{id}/payments
    @GetMapping("/{id}/payments")
    public List<PaymentResponse> listPayments(@PathVariable Long id) {
        return preorderService.listPayments(id);
    }
}
