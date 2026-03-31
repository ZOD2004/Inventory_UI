package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryNode {
    private Long warehouseId;
    private String warehouseName;
    private Long productId;
    private String productName;
    private Long currentStock;
    private boolean isWarehouse;
    private List<InventoryNode> children = new ArrayList<>();


    public void setIsWarehouse(boolean b) {
        isWarehouse = b;
    }
}
