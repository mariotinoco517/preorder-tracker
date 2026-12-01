package com.preorder.tracker.repository;

import com.preorder.tracker.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {
}
