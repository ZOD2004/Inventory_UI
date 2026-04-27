package com.example.service;

import com.example.dto.TransferDto;
import com.example.dto.projection.TransferProjection;
import com.example.entity.Products;
import com.example.entity.StockBalances;
import com.example.entity.Warehouses;
import com.example.exceptionutil.StockNotFoundException;
import com.example.exceptionutil.WarehouseNotFoundException;
import com.example.repository.ProductRepository;
import com.example.repository.StockBalanceRepository;
import com.example.repository.StockTransferDetailRepository;
import com.example.repository.WarehouseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class WarehouseTransferService {

    private StockTransferDetailRepository stockTransferDetailRepository;
    private WarehouseRepository warehouseRepository;
    private StockBalanceRepository stockBalanceRepository;
    private ProductRepository productRepository;


    public WarehouseTransferService(StockTransferDetailRepository stockTransferDetailRepository, WarehouseRepository warehouseRepository, StockBalanceRepository stockBalanceRepository, ProductRepository productRepository){
        this.stockTransferDetailRepository = stockTransferDetailRepository;
        this.warehouseRepository = warehouseRepository;
        this.stockBalanceRepository = stockBalanceRepository;
        this.productRepository = productRepository;
    }

    public Page<TransferDto> getTransferGrid(Pageable pageable,Integer days) {

        Page<TransferProjection> data = stockTransferDetailRepository.transferDetailByDate(pageable, days);

        return data.map(p -> new TransferDto(
                p.getSourceWarehouse(),
                p.getDestinationWarehouse(),
                p.getProductId(),
                p.getProductName(),
                p.getQuantity(),
                p.getMovementDate()

        ));
    }

    public Page<TransferDto> getNonTransferredProducts(Pageable pageable, Integer days) {
        Page<TransferProjection> data = stockTransferDetailRepository.nonTransferDetailByDate(pageable,days);

        return data.map(p->new TransferDto(
                p.getProductName(),
                p.getProductId()
        ));
    }

    public void executeTransfer(TransferDto transferDto) {
        Warehouses sourceWh = warehouseRepository.findByWarehouseName(transferDto.getSourceWarehouse())
                .orElseThrow(() -> new WarehouseNotFoundException("Warehouse Not found with name:"+transferDto.getSourceWarehouse()));
        Warehouses destWh = warehouseRepository.findByWarehouseName(transferDto.getDestinationWarehouse())
                .orElseThrow(() -> new WarehouseNotFoundException("Warehouse Not found with name:"+transferDto.getDestinationWarehouse()));
        StockBalances sourceStock = stockBalanceRepository.findByIdWarehouseIdAndIdProductId(sourceWh.getWarehouseId(), transferDto.getProductId())
                .orElseThrow(() -> new StockNotFoundException("Warehouse Not found with name:"+transferDto.getSourceWarehouse()+"productName :"+transferDto.getProductName()));

        Products product = productRepository.findById(transferDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + transferDto.getProductId()));

        if (sourceStock.getQuantity() < transferDto.getQuantity()) {
            throw new RuntimeException("Insufficient stock in " + sourceWh.getWarehouseName());
        }
        sourceStock.setQuantity(sourceStock.getQuantity() - transferDto.getQuantity());
        stockBalanceRepository.save(sourceStock);

        StockBalances destStock = stockBalanceRepository.findByIdWarehouseIdAndIdProductId(destWh.getWarehouseId(), product.getProductId())
                .orElseGet(() -> {
                    StockBalances newStock = new StockBalances();
                    newStock.setWarehouse(destWh);
                    newStock.setProduct(product);
                    newStock.setQuantity(0L);
                    return newStock;
                });

        destStock.setQuantity(destStock.getQuantity() + transferDto.getQuantity());
        destStock.setLastUpdated(LocalDateTime.now());
        stockBalanceRepository.save(destStock);
    }
}
