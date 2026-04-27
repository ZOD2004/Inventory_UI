package com.example.entity;
import com.example.dto.projection.InventoryItem;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "ui_products")
@Getter
@Setter
@ToString(exclude = {"category", "unit"})
public class Products implements InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(nullable = false, length = 100)
    private String productName;

    @Column(columnDefinition = "DATE DEFAULT (CURRENT_DATE)")
    private LocalDate manufacturedDate;

    @Column(columnDefinition = "DATE DEFAULT (DATE_ADD(CURRENT_DATE, INTERVAL 6 MONTH))")
    private LocalDate expDate;

    @Column(columnDefinition = "FLOAT DEFAULT 0.0 CHECK (price>=0)")
    private Long price;

    @Column(columnDefinition = "INT DEFAULT 3 CHECK (reorder_quantity>=0)")
    private Long reorderQuantity;

    @Column(columnDefinition = "INT DEFAULT 1")
    private Long productSqUnit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ProductCategories category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    private UnitsOfMeasure unit;

    @Override public String getDisplayName() { return productName; }
    @Override public Long getId() { return productId; }
}

