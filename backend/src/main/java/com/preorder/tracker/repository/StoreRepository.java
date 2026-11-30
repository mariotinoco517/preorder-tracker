package com.preorder.tracker.repository;

import com.preorder.tracker.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;

// TODO(repo-1): Extend JpaRepository<Store, Long> (entity type, ID type).
//  You get save, findById, findAll, existsById, deleteById, ... for free.
//  Interview Q: where's the implementation class? (Spring Data generates a proxy at startup. No @Repository
//  is needed because Spring Data detects interfaces that extend Repository.)
public interface StoreRepository {
}
