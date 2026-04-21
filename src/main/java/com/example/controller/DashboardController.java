package com.example.controller;

import com.example.dto.StockSummary;
import com.example.service.DashBoardService;
import com.vaadin.flow.data.provider.QuerySortOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DashboardController {
    DashBoardService dashBoardService;

    public DashboardController(DashBoardService dashBoardService){
        this.dashBoardService = dashBoardService;
    }
    @GetMapping("dashboard")
    public ResponseEntity<Page<StockSummary>> getStockSummary(Pageable pageable){
        Page<StockSummary> currPage = dashBoardService.getStockSummary(pageable);
        return new ResponseEntity<>(currPage, HttpStatus.OK);
    }
}
