package com.preorder.tracker.controller;

import java.util.List;

import com.preorder.tracker.dto.CreateStoreRequest;
import com.preorder.tracker.dto.StoreResponse;
import com.preorder.tracker.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controllers stay thin: map HTTP to a service call and pick the status code. No business logic here.
 */
// TODO(controller-1): @RestController
// TODO(controller-2): @RequestMapping("/api/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    // TODO(controller-3): Map to POST. In the parameter list, add @Valid @RequestBody before CreateStoreRequest:
    //  @RequestBody = deserialize the JSON body into the record; @Valid = run its validation annotations
    //  (a failure throws MethodArgumentNotValidException -> your 400 handler).
    public ResponseEntity<StoreResponse> create(CreateStoreRequest request) {
        // TODO(controller-4): Return 201 Created with the body:
        //  ResponseEntity.status(HttpStatus.CREATED).body(storeService.create(request))
        throw new UnsupportedOperationException("TODO: StoreController.create");
    }

    // TODO(controller-5): Map to GET. Returning a plain object means 200 OK.
    public List<StoreResponse> findAll() {
        return storeService.findAll();
    }
}
