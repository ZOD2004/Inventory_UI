package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MultiWarehouseDto {
    private Long productId;
    private String productName;
    private Long activeWarehouses;
    private Long totalStock;
}