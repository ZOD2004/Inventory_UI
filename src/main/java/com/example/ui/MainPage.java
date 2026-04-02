package com.example.ui;

import com.example.dto.StockSummary;
import com.example.service.DashBoardService;
import com.example.ui.util.RefreshBotton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDateTime;

@Route(value = "dashboard", layout = MainLayout.class)
@PageTitle("DashBoard")
public class MainPage extends VerticalLayout implements RefreshBotton {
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
            return dashBoardService.getStockSummary(currentPage,pageSize,query.getSortOrders()).stream();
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

}
