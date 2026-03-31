package com.example.repository;

import com.example.dto.ProductReorderNode;
import com.example.entity.Warehouses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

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
	)AS current_stock,p.product_sq_unit,w.capacity FROM task_products p CROSS JOIN task_warehouses w
	LEFT JOIN task_stock_balances sb ON sb.warehouse_id = w.warehouse_id AND sb.product_id = p.product_id
	LEFT JOIN task_stock_adjustments sa ON sa.warehouse_id = w.warehouse_id AND sa.product_id = p.product_id
	GROUP BY w.warehouse_id,w.warehouse_name,p.product_id,p.product_name
	ORDER BY w.warehouse_id,p.product_id;
""",
            countQuery = """
        SELECT COUNT(*) 
        FROM task_warehouses
    """
            ,nativeQuery = true)
    List<Object[]> getWarehouseStockView();

    @Query(value = "SELECT " +
            "b.warehouse_id AS warehouseId, " +
            "p.product_id AS productId, " +
            "p.reorder_quantity AS reorderQuantity " +
            "FROM task_products p " +
            "JOIN task_stock_balances b ON p.product_id = b.product_id",
            nativeQuery = true)
    List<ProductReorderNode> getReorderQuantity();
}

