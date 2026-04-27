package com.example.controller;

import com.example.dto.MultiWarehouseDto;
import com.example.dto.projection.ProductReorderNode;
import com.example.entity.StockBalances;
import com.example.service.CurrentStockService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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

    @PatchMapping("/stock/patch")
    public ResponseEntity<Void> updateStock(
           @RequestParam Long warehouseId,
           @RequestParam Long productId,
           @RequestParam Long newStock){
        currentStockService.patchStock(warehouseId,productId,newStock);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
    @PutMapping("/stock/update")
    public ResponseEntity<Void> updateStock(@RequestBody StockBalances stockBalances){
        currentStockService.updateStock(stockBalances);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PostMapping("/stock/add")
    public ResponseEntity<StockBalances> addStock(@RequestBody StockBalances stockBalances){
        return new ResponseEntity<>(currentStockService.addStock(stockBalances),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/stock/delete")
    public ResponseEntity<Void> deleteStock(@RequestParam Long warehouseId,@RequestParam Long productId){
        currentStockService.deleteStock(warehouseId,productId);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
