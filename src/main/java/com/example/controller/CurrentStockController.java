package com.example.controller;

import com.example.dto.MultiWarehouseDto;
import com.example.dto.projection.ProductReorderNode;
import com.example.service.CurrentStockService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CurrentStockController {
    private CurrentStockService currentStockService;
    public CurrentStockController(CurrentStockService currentStockService){
        this.currentStockService = currentStockService;
    }

    @GetMapping("/inventory")
    public ResponseEntity<List<Object[]>> getWarehouseInventory() {
        List<Object[]> inventory = currentStockService.getWarehouseInventory();
        return ResponseEntity.ok(inventory);
    }

    @GetMapping("/reorderquantities")
    public ResponseEntity<List<ProductReorderNode>> getReorderQuantities() {
        List<ProductReorderNode> reorderNodes = currentStockService.getReorderQuantity();
        return ResponseEntity.ok(reorderNodes);
    }

    @GetMapping("/multiwarehouse")
    public ResponseEntity<Page<MultiWarehouseDto>> getMultiWarehouseProducts(Pageable pageable) {
        Page<MultiWarehouseDto> page = currentStockService.getMultiWarehouseProducts(pageable);
        return ResponseEntity.ok(page);
    }

    @PostMapping("/stock/add")
    @PutMapping("/stock/update/{id}")
    @PatchMapping("/stock/patch/{id}")

}
