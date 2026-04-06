package com.example.dto;


import java.time.LocalDate;

public interface TransferProjection {
    String getSourceWarehouse();
    String getDestinationWarehouse();
    String getProductName();
    Long getQuantity();
    LocalDate getMovementDate();
    Long getProductId();
}