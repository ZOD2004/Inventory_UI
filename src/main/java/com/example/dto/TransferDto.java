package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferDto {
    String sourceWarehouse;
    String destinationWarehouse;
    String productName;
    Long quantity;
    LocalDate movementDate;
}
