package com.example.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventoryNode {
    private Long warehouseId;
    private String warehouseName;
    private Long productId;
    private String productName;
    private Long currentStock;
    private Long warehouseCap;
    private boolean isWarehouse;
    private Long totalOccupied;
    private List<InventoryNode> children = new ArrayList<>();


    public void setIsWarehouse(boolean b) {
        isWarehouse = b;
    }

    public boolean getIsWarehouse() {
        return isWarehouse;
    }
}
