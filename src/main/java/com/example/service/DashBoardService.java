package com.example.service;

import com.example.dto.StockSummary;
import com.example.repository.StockBalanceRepository;
import com.vaadin.flow.data.provider.QuerySortOrder;
import com.vaadin.flow.data.provider.SortDirection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashBoardService {
    private StockBalanceRepository stockBalanceRepository;

    public DashBoardService(StockBalanceRepository stockBalanceRepository){
        this.stockBalanceRepository = stockBalanceRepository;
    }

    public Page<StockSummary> getStockSummary(int currentPage, int pageSize, List<QuerySortOrder> sortOrders){
        List<Sort.Order> orders = sortOrders.stream()
                .map(order -> order.getDirection() == SortDirection.ASCENDING
                        ? Sort.Order.asc(order.getSorted())
                        : Sort.Order.desc(order.getSorted()))
                .toList();
        Pageable pageable = PageRequest.of(currentPage, pageSize,Sort.by(orders));
        return stockBalanceRepository.getStockSummary(pageable);
    }

}
