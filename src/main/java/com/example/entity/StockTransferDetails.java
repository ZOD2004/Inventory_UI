package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ui_stock_transfer_details")
@Data
public class StockTransferDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transferDetailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movement_id")
    private StockMovements movement;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Products product;

    @Column(nullable = false)
    private Long quantity;
}

