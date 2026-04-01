package com.example.ui;

import com.example.dto.StockSummary;
import com.example.service.DashBoardService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDateTime;

@Route(value = "dashboard", layout = MainLayout.class)
@PageTitle("DashBoard")
public class MainPage extends VerticalLayout {
    private DashBoardService dashBoardService;


    Grid<StockSummary> grid = new Grid<>();
    Button refreshButton;
    public MainPage(DashBoardService dashBoardService){

        this.dashBoardService=dashBoardService;
        H1 name = new H1("Live Movement");
        createRefreshButton();
        setHeightFull();
        setSizeFull();
        createStockSummaryGrid();
        loadStockSummaryGrid();
        add(name,refreshButton,grid);
    }

    private void createRefreshButton() {
        refreshButton = new Button(new Icon(VaadinIcon.REFRESH));
        refreshButton.getStyle().set("align-self", "flex-end");
        refreshButton.getStyle().setBorderRadius("40px");
        LocalDateTime lastUpdated = LocalDateTime.now();
        refreshButton.setText("LastUpdated : "+lastUpdated);
        refreshButton.addClickListener(event -> {
            System.out.println("Refresh button clicked!");
            refreshButton.setText("LastUpdated : "+LocalDateTime.now());
            loadStockSummaryGrid();
        });
    }

    private void loadStockSummaryGrid() {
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
