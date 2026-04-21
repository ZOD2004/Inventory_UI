package com.example.controller;

import com.example.dto.TransferDto;
import com.example.service.WarehouseTransferService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class WarehouseTransferController {
    WarehouseTransferService warehouseTransferService;
    public WarehouseTransferController(WarehouseTransferService warehouseTransferService){
        this.warehouseTransferService = warehouseTransferService;
    }
    @GetMapping({"/movements/transfer/{days}","/movements/transfer"})
    public ResponseEntity<Page<TransferDto>> getTransferGrid(Pageable pageable,@PathVariable(required = false) Optional<Integer> days){
        Integer day = days.orElse(null);
        return new ResponseEntity<>(warehouseTransferService.getTransferGrid(pageable,day), HttpStatus.OK);
    }
    @GetMapping({"/movements/nontransfer/{days}","/movements/nontransfer"})
    public ResponseEntity<Page<TransferDto>> getNonTransferredProducts(Pageable pageable,@PathVariable(required = false) Optional<Integer>  days){
        Integer day = days.orElse(null);
        return new ResponseEntity<>(warehouseTransferService.getNonTransferredProducts(pageable,day), HttpStatus.OK);
    }



}
