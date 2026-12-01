package com.preorder.tracker.repository;

import com.preorder.tracker.model.Preorder;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreorderRepository extends JpaRepository<Preorder, Long> {
    @EntityGraph(attributePaths = {"store", "payments"})
    List<Preorder> findAll();
}
