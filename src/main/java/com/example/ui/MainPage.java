package com.example.ui;

import com.example.dto.StockSummary;
import com.example.service.DashBoardService;
import com.example.ui.util.RefreshButton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.QuerySortOrder;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@Route(value = "dashboard", layout = MainLayout.class)
@PageTitle("DashBoard")
public class MainPage extends VerticalLayout implements RefreshButton {
    private DashBoardService dashBoardService;

    Button refreshButton;
    Grid<StockSummary> grid = new Grid<>();

    public MainPage(DashBoardService dashBoardService){

        this.dashBoardService=dashBoardService;
        H1 name = new H1("Live Movement");
        refreshButton = createRefreshButton();
        setHeightFull();
        setSizeFull();
        createStockSummaryGrid();
        loadGrid();
        add(name,refreshButton,grid);
    }

    @Override
    public void loadGrid() {
        grid.setItems(query -> {
            int currentPage = query.getOffset() / query.getLimit();
            int pageSize = query.getLimit();
            // added comment for git
            Pageable pageable = PageRequest.of(currentPage,pageSize,convertToSpringSort(query.getSortOrders()));
            return dashBoardService.getStockSummary(pageable).stream();
        });
    }

    private void createStockSummaryGrid() {
        grid.setSizeFull();
        grid.setHeightFull();
        grid.addColumn(StockSummary::getWarehouseName)
                .setHeader("warehouseName")
                .setSortProperty("warehouseName");

        grid.addColumn(StockSummary::getProductName)
                .setHeader("productName");

        grid.addColumn(StockSummary::getInitialBalance)
                .setHeader("initialBalance");
        grid.addColumn(StockSummary::getAdjustment)
                .setHeader("After Adjustment");

        grid.addColumn(StockSummary::getCurrentStock)
                .setHeader("currentStock")
                .setSortProperty("currentStock");
    }
    private Sort convertToSpringSort(List<QuerySortOrder> sortOrders) {
        if (sortOrders == null || sortOrders.isEmpty()) {
            return Sort.unsorted();
        }
        List<Sort.Order> orders = sortOrders.stream()
                .map(order -> new Sort.Order(
                        order.getDirection() == SortDirection.ASCENDING
                                ? Sort.Direction.ASC
                                : Sort.Direction.DESC,
                        order.getSorted()
                ))
                .toList();
        return Sort.by(orders);
    }
}