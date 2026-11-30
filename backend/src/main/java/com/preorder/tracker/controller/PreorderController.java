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

// TODO(controller-1): @RestController
// TODO(controller-2): @RequestMapping("/api/preorders")
public class PreorderController {

    private final PreorderService preorderService;

    public PreorderController(PreorderService preorderService) {
        this.preorderService = preorderService;
    }

    // TODO(controller-3): POST /api/preorders. Add @Valid @RequestBody to the parameter and return 201 Created.
    public ResponseEntity<PreorderResponse> create(CreatePreorderRequest request) {
        throw new UnsupportedOperationException("TODO: PreorderController.create");
    }

    // TODO(controller-5): GET /api/preorders
    public List<PreorderResponse> findAll() {
        return preorderService.findAll();
    }

    // TODO(controller-6): GET /api/preorders/{id}. Use @GetMapping("/{id}") and put @PathVariable on the id
    //  parameter to bind the {id} part of the URL to it.
    public PreorderResponse findById(Long id) {
        return preorderService.findById(id);
    }

    // TODO(controller-7): PUT /api/preorders/{id}. Add @PathVariable on id and @Valid @RequestBody on request. 200 OK.
    //  Interview Q: PUT is idempotent and POST isn't. What does that mean?
    public PreorderResponse update(Long id, UpdatePreorderRequest request) {
        return preorderService.update(id, request);
    }

    // TODO(controller-8): DELETE /api/preorders/{id} -> 204 No Content: ResponseEntity.noContent().build()
    public ResponseEntity<Void> delete(Long id) {
        throw new UnsupportedOperationException("TODO: PreorderController.delete");
    }

    // TODO(controller-9): POST /api/preorders/{id}/payments -> 201 Created
    public ResponseEntity<PaymentResponse> addPayment(Long id, CreatePaymentRequest request) {
        throw new UnsupportedOperationException("TODO: PreorderController.addPayment");
    }

    // TODO(controller-10): GET /api/preorders/{id}/payments
    public List<PaymentResponse> listPayments(Long id) {
        return preorderService.listPayments(id);
    }
}
