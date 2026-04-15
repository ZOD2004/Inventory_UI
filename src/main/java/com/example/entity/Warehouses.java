package com.example.entity;
import com.example.dto.projection.InventoryItem;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ui_warehouses")
@Data
public class Warehouses implements InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long warehouseId;

    @Column(length = 100)
    private String warehouseName;

    @Column(nullable = false, length = 255)
    private String location;

    private Long capacity;

    @Override public String getDisplayName() { return warehouseName; }
    @Override public Long getId() { return warehouseId; }
}
