package com.preorder.tracker.repository;

import com.preorder.tracker.model.Preorder;
import org.springframework.data.jpa.repository.JpaRepository;

// TODO(repo-1): Extend JpaRepository<Preorder, Long>
//
// Optional (N+1 talking point): findAll() followed by preorder.getStore() for each row fires 1 + N queries.
// You can fix it by overriding findAll in this interface with a fetch hint:
//   @EntityGraph(attributePaths = {"store"})
//   List<Preorder> findAll();
public interface PreorderRepository {
}
