package com.example.dto.projection;


import java.time.LocalDate;

public interface TransferProjection {
    String getSourceWarehouse();
    String getDestinationWarehouse();
    Long getProductId();
    String getProductName();
    Long getQuantity();
    LocalDate getMovementDate();
}