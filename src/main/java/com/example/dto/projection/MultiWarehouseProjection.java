package com.example.dto.projection;

public interface MultiWarehouseProjection {
    Long getProductId();
    String getProductName();
    Long getActiveWarehouses();
    Long getTotalStock();
}