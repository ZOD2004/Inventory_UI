package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "ui_stock_movements")
@Data
public class StockMovements {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movementId;

    @Column(columnDefinition = "DATE DEFAULT (CURRENT_DATE)")
    private LocalDate movementDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_warehouse_id")
    private Warehouses sourceWarehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dest_warehouse_id")
    private Warehouses destWarehouse;

    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isSuccess;
}


