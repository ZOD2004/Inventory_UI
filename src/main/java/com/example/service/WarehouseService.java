package com.example.service;

import com.example.entity.Warehouses;
import com.example.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseService{

    private WarehouseRepository warehouseRepository;

    public WarehouseService(WarehouseRepository warehouseRepository){
        this.warehouseRepository = warehouseRepository;
    }

    public Warehouses saveWarehouse(Warehouses warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public List<Warehouses> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    public Optional<Warehouses> getWarehouseById(Long id) {
        return warehouseRepository.findById(id);
    }

    public Warehouses updateWarehouse(Long id, Warehouses details) {
        return warehouseRepository.findById(id)
                .map(wh -> {
                    wh.setWarehouseName(details.getWarehouseName());
                    wh.setLocation(details.getLocation());
                    wh.setCapacity(details.getCapacity());
                    return warehouseRepository.save(wh);
                })
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
    }

    public void deleteWarehouse(Long id) {
        warehouseRepository.deleteById(id);
    }
}