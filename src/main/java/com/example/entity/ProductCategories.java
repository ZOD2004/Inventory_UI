package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ui_product_categories")
@Data
public class ProductCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    @Column(nullable = false, length = 100)
    private String categoryName;
}


