package com.preorder.tracker.service;

import java.util.List;

import com.preorder.tracker.dto.CreateStoreRequest;
import com.preorder.tracker.dto.StoreResponse;
import com.preorder.tracker.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// TODO(service-1): Register this class as a Spring bean in the service layer: @Service
// TODO(service-2): Default every method to a read-only transaction: @Transactional(readOnly = true)
public class StoreService {

    private final StoreRepository storeRepository;

    // Constructor injection: Spring sees the single constructor and passes in the StoreRepository bean.
    // No @Autowired needed when a class has exactly one constructor. The field can be final (immutable)
    // and a unit test can just call `new StoreService(mockRepo)`.
    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    // TODO(service-3): This method writes, so override the class default with a read-write transaction: @Transactional
    public StoreResponse create(CreateStoreRequest request) {
        // TODO(service-4):
        //  1. new Store(request.name(), request.website())
        //  2. storeRepository.save(store)   (returns the saved entity, now with an id)
        //  3. return StoreResponse.from(saved)
        throw new UnsupportedOperationException("TODO: StoreService.create");
    }

    public List<StoreResponse> findAll() {
        // TODO(service-5): storeRepository.findAll(), then stream().map(StoreResponse::from).toList()
        throw new UnsupportedOperationException("TODO: StoreService.findAll");
    }
}
