package com.example.service;

import com.example.dto.ProductReorderNode;
import com.example.entity.InventoryItem;
import com.example.entity.Products;
import com.example.entity.Warehouses;
import com.example.repository.ProductRepository;
import com.example.repository.WarehouseRepository;
import com.vaadin.flow.component.treegrid.TreeGrid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CurrentStockService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    public CurrentStockService(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }
    public List<Object[]> getWarehouseInventory(){
        return warehouseRepository.getWarehouseStockView();
    }

    public List<ProductReorderNode> getReorderQuantity() {
        return warehouseRepository.getReorderQuantity();
    }
}
