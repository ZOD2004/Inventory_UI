package com.example.repository;

import com.example.dto.StockSummary;
import com.example.entity.StockBalances;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockBalanceRepository extends JpaRepository<StockBalances, StockBalances.StockId> {
    List<StockBalances> findByWarehouseWarehouseId(Long warehouseId);
    @Query(value = """
    WITH adjustment_summary AS (
        SELECT
            warehouse_id,
            product_id,
            CAST(SUM(quantity) AS SIGNED) AS total_adjustment_qty
        FROM ui_stock_adjustments
        GROUP BY warehouse_id, product_id
    )
    SELECT
        w.warehouse_name AS warehouseName,
        p.product_name AS productName,

        CAST(sb.quantity AS SIGNED) AS initialBalance,

        CAST(COALESCE(adj.total_adjustment_qty, 0) AS SIGNED) AS adjustment,

        CAST(
            sb.quantity + COALESCE(adj.total_adjustment_qty, 0)
            AS SIGNED
        ) AS currentStock

    FROM ui_stock_balances sb
    JOIN ui_warehouses w ON sb.warehouse_id = w.warehouse_id
    JOIN ui_products p ON sb.product_id = p.product_id

    LEFT JOIN adjustment_summary adj
        ON sb.warehouse_id = adj.warehouse_id
        AND sb.product_id = adj.product_id

    ORDER BY w.warehouse_name, p.product_name
    """,
            countQuery = """
        SELECT COUNT(*) 
        FROM ui_stock_balances
    """,
            nativeQuery = true)
    Page<StockSummary> getStockSummary(Pageable pageable);

    Optional<StockBalances> findByIdWarehouseIdAndIdProductId(Long warehouseId, Long productId);
}

