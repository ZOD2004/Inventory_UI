package com.example.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ui_units_of_measure")
@Data
public class UnitsOfMeasure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long unitId;

    @Column(nullable = false, length = 50)
    private String measurementUnit;
}


