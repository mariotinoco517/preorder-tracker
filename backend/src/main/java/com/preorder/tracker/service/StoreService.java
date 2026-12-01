package com.preorder.tracker.service;

import com.preorder.tracker.dto.CreateStoreRequest;
import com.preorder.tracker.dto.StoreResponse;
import com.preorder.tracker.model.Store;
import com.preorder.tracker.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StoreService {

    private final StoreRepository storeRepository;

    // Constructor injection: Spring sees the single constructor and passes in the StoreRepository bean.
    // No @Autowired needed when a class has exactly one constructor. The field can be final (immutable)
    // and a unit test can just call `new StoreService(mockRepo)`.
    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Transactional
    public StoreResponse create(CreateStoreRequest request) {
        Store store = new Store(request.name(), request.website());
        return StoreResponse.from(storeRepository.save(store));
    }

    public List<StoreResponse> findAll() {
        return storeRepository.findAll().stream().map(StoreResponse::from).toList();
    }
}
