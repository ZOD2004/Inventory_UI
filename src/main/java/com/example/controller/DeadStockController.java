package com.example.controller;

import com.example.dto.TransferDto;
import com.example.service.DeadStockService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DeadStockController {
    private DeadStockService deadStockService;
    public DeadStockController(DeadStockService deadStockService){
        this.deadStockService = deadStockService;
    }
    @GetMapping("movements/dead")
    public ResponseEntity<Page<TransferDto>> getDeadStock(Pageable pageable){
        return new ResponseEntity<>(deadStockService.getDeadStock(pageable),HttpStatus.OK);
    }
}
