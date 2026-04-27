package com.example.repository;

import com.example.dto.projection.MultiWarehouseProjection;
import com.example.dto.projection.ProductReorderNode;
import com.example.entity.Warehouses;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouses,Long> {
    @Query(value = """

            SELECT w.warehouse_id,w.warehouse_name,p.product_id,p.product_name,COALESCE(sb.quantity,0)+
	COALESCE(
		SUM(
			case
				when sa.quantity IS NULL then 0
				when sa.stock_adjustment_date >= sb.last_updated THEN sa.quantity
				ELSE 0\s
			END 	
		),0
	)AS current_stock,p.product_sq_unit,w.capacity FROM ui_products p CROSS JOIN ui_warehouses w
	LEFT JOIN ui_stock_balances sb ON sb.warehouse_id = w.warehouse_id AND sb.product_id = p.product_id
	LEFT JOIN ui_stock_adjustments sa ON sa.warehouse_id = w.warehouse_id AND sa.product_id = p.product_id
	GROUP BY w.warehouse_id,w.warehouse_name,p.product_id,p.product_name
	ORDER BY w.warehouse_id,p.product_id;
""",
            countQuery = """
        SELECT COUNT(*) 
        FROM ui_warehouses
    """
            ,nativeQuery = true)
    List<Object[]> getWarehouseStockView();

    @Query(value = "SELECT " +
            "b.warehouse_id AS warehouseId, " +
            "p.product_id AS productId, " +
            "p.reorder_quantity AS reorderQuantity " +
            "FROM ui_products p " +
            "JOIN ui_stock_balances b ON p.product_id = b.product_id",
            nativeQuery = true)
    List<ProductReorderNode> getReorderQuantity();

    @Query(value = """
    SELECT 
        p.product_id AS productId,
        p.product_name AS productName,
        COUNT(DISTINCT rt.warehouse_id) AS activeWarehouses,
        SUM(rt.current_qty) AS totalStock
    FROM (
        SELECT product_id, warehouse_id, quantity AS current_qty 
        FROM ui_stock_balances

        UNION ALL 

        SELECT td.product_id, sm.source_warehouse_id AS warehouse_id, -td.quantity 
        FROM ui_stock_transfer_details td
        JOIN ui_stock_movements sm 
            ON td.movement_id = sm.movement_id

        UNION ALL 

        SELECT td.product_id, sm.dest_warehouse_id AS warehouse_id, td.quantity 
        FROM ui_stock_transfer_details td
        JOIN ui_stock_movements sm 
            ON td.movement_id = sm.movement_id
    ) rt
    JOIN ui_products p ON p.product_id = rt.product_id
    GROUP BY p.product_id, p.product_name
    HAVING COUNT(DISTINCT rt.warehouse_id) > 1
       AND SUM(rt.current_qty) > 0
    """,
            countQuery = """
    SELECT COUNT(*) FROM (
        SELECT p.product_id
        FROM (
            SELECT product_id, warehouse_id, quantity AS current_qty 
            FROM ui_stock_balances

            UNION ALL 

            SELECT td.product_id, sm.source_warehouse_id AS warehouse_id, -td.quantity 
            FROM ui_stock_transfer_details td
            JOIN ui_stock_movements sm 
                ON td.movement_id = sm.movement_id

            UNION ALL 

            SELECT td.product_id, sm.dest_warehouse_id AS warehouse_id, td.quantity 
            FROM ui_stock_transfer_details td
            JOIN ui_stock_movements sm 
                ON td.movement_id = sm.movement_id
        ) rt
        JOIN ui_products p ON p.product_id = rt.product_id
        GROUP BY p.product_id
        HAVING COUNT(DISTINCT rt.warehouse_id) > 1
           AND SUM(rt.current_qty) > 0
    ) count_table
    """,
            nativeQuery = true)
    Page<MultiWarehouseProjection> getMultiWarehouseProducts(Pageable pageable);

    Optional<Warehouses> findByWarehouseName(String name);

}

