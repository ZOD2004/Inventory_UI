package com.example.repository;

import com.example.dto.projection.TransferProjection;

import com.example.entity.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {

    @Query(
            nativeQuery = true,
            value = """
            SELECT DISTINCT p.product_id, p.product_name
            FROM task_products p
            JOIN task_stock_balances sb
                ON p.product_id = sb.product_id
                AND sb.quantity > 0
            LEFT JOIN task_stock_transfer_details std
                ON p.product_id = std.product_id
            LEFT JOIN task_stock_movements sm
                ON std.movement_id = sm.movement_id
            WHERE sm.movement_id IS NULL
        """,
            countQuery = """
            SELECT COUNT(DISTINCT p.product_id)
            FROM task_products p
            JOIN task_stock_balances sb
                ON p.product_id = sb.product_id
                AND sb.quantity > 0
            LEFT JOIN task_stock_transfer_details std
                ON p.product_id = std.product_id
            LEFT JOIN task_stock_movements sm
                ON std.movement_id = sm.movement_id
            WHERE sm.movement_id IS NULL
        """
    )
    Page<TransferProjection> getDeadStock(Pageable pageable);
}