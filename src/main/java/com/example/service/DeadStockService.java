package com.example.service;

import com.example.dto.TransferDto;
import com.example.dto.projection.TransferProjection;
import com.example.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
@Service
public class DeadStockService {
    ProductRepository productRepository;
    public DeadStockService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }
    public Page<TransferDto> getDeadStock(Pageable pageable) {
        Page<TransferProjection> data = productRepository.getDeadStock(pageable);
        return data.map(p->new TransferDto(
                p.getProductName(),
                p.getProductId()
        ));
    }
}
