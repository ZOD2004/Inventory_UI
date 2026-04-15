package com.example.repository;

import com.example.dto.projection.TransferProjection;
import com.example.entity.StockTransferDetails;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface StockTransferDetailRepository extends JpaRepository<StockTransferDetails,Long> {
    List<StockTransferDetails> findByMovementMovementId(Long movementId);

    @Query(value = """
        SELECT 
            sw.warehouse_name AS sourceWarehouse, 
            dw.warehouse_name AS destinationWarehouse, 
            p.product_name AS productName, 
            tran.quantity AS quantity,
            mov.movement_date AS movementDate
        FROM task_stock_movements mov
        JOIN task_stock_transfer_details tran ON mov.movement_id = tran.movement_id
        JOIN task_warehouses sw ON sw.warehouse_id = mov.source_warehouse_id
        JOIN task_warehouses dw ON dw.warehouse_id = mov.dest_warehouse_id
        JOIN task_products p ON p.product_id = tran.product_id
            WHERE (:days IS NULL
               OR mov.movement_date >= DATE_SUB(CURRENT_DATE(), INTERVAL :days DAY))
        """,
            countQuery = """
    SELECT count(*) FROM task_stock_movements mov 
    WHERE (:days IS NULL OR mov.movement_date >= DATE_SUB(CURRENT_DATE(), INTERVAL :days DAY))
    """,
            nativeQuery = true)
        Page<TransferProjection> transferDetailByDate(Pageable pageable, @Param("days") Integer days);


    @Query(value = """
    SELECT 
        p.product_id AS productId, 
        p.product_name AS productName
    FROM task_products p
    WHERE NOT EXISTS (
        SELECT 1
        FROM task_stock_transfer_details td
        JOIN task_stock_movements sm 
            ON td.movement_id = sm.movement_id
        WHERE td.product_id = p.product_id
        AND (:days IS NULL
             OR sm.movement_date > DATE_SUB(CURRENT_DATE(), INTERVAL :days DAY))
    )
    """,
            countQuery = """
    SELECT COUNT(*)
    FROM task_products p
    WHERE NOT EXISTS (
        SELECT 1
        FROM task_stock_transfer_details td
        JOIN task_stock_movements sm 
            ON td.movement_id = sm.movement_id
        WHERE td.product_id = p.product_id
        AND (:days IS NULL 
             OR sm.movement_date > DATE_SUB(CURRENT_DATE(), INTERVAL :days DAY))
    )
    """,
            nativeQuery = true)
    Page<TransferProjection> nonTransferDetailByDate(Pageable pageable, @Param("days") Integer days);
}

