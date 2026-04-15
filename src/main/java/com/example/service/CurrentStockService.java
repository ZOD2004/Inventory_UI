package com.example.service;

import com.example.dto.MultiWarehouseDto;
import com.example.dto.projection.MultiWarehouseProjection;
import com.example.dto.projection.ProductReorderNode;
import com.example.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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


    public Page<MultiWarehouseDto> getMultiWarehouseProducts(Pageable pageable) {

        Page<MultiWarehouseProjection> page = warehouseRepository.getMultiWarehouseProducts(pageable);

        return page.map(p -> new MultiWarehouseDto(
                p.getProductId(),
                p.getProductName(),
                p.getActiveWarehouses(),
                p.getTotalStock()
        ));
    }
}
