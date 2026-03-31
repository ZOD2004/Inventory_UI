package com.example.repository;

import com.example.entity.StockTransferDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockTransferDetailRepository extends JpaRepository<StockTransferDetails,Long> {
    List<StockTransferDetails> findByMovementMovementId(Long movementId);
}

