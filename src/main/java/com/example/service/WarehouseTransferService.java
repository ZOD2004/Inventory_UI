package com.example.service;

import com.example.dto.TransferDto;
import com.example.dto.TransferProjection;
import com.example.repository.StockTransferDetailRepository;
import com.example.ui.WarehouseTransfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Stream;

@Service
public class WarehouseTransferService {

    private StockTransferDetailRepository stockTransferDetailRepository;

    public WarehouseTransferService(StockTransferDetailRepository stockTransferDetailRepository){
        this.stockTransferDetailRepository = stockTransferDetailRepository;
    }

    public Page<TransferDto> getTransferGrid(Pageable pageable,int days) {

        Page<TransferProjection> data = stockTransferDetailRepository.transferDetailByDate(pageable, days);

        return data.map(p -> new TransferDto(
                p.getSourceWarehouse(),
                p.getDestinationWarehouse(),
                p.getProductId(),
                p.getProductName(),
                p.getQuantity(),
                p.getMovementDate()

        ));
    }

    public Page<TransferDto> getNonTransferredProducts(Pageable pageable, int days) {
        Page<TransferProjection> data = stockTransferDetailRepository.nonTransferDetailByDate(pageable,days);

        return data.map(p->new TransferDto(
                p.getSourceWarehouse(),
                p.getDestinationWarehouse(),
                p.getProductId(),
                p.getProductName(),
                p.getQuantity(),
                p.getMovementDate()
        ));
    }
}
