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

@Route("/dashboard")
@PageTitle("DashBoard")
public class MainPage extends HorizontalLayout {
    private DashBoardService dashBoardService;

    private SideNav nav;
    Grid<StockSummary> grid = new Grid<>();
    Button refreshButton;
    public MainPage(DashBoardService dashBoardService){
        nav = new SideNav();
        this.dashBoardService=dashBoardService;
        H1 name = new H1("Live Movement");
        createRefreshButton();
        setHeightFull();
        setSizeFull();
        createSideNav();
        createStockSummaryGrid();
        loadStockSummaryGrid();
        add(nav,new VerticalLayout(name,refreshButton,grid));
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

    private void createSideNav() {

        SideNavItem dashboard = new SideNavItem("Dashboard", "/dashboard", VaadinIcon.DASHBOARD.create());
        nav.addItem(dashboard);

        SideNavItem inventory = new SideNavItem("Inventory");
        inventory.setPrefixComponent(VaadinIcon.PACKAGE.create());
        inventory.addItem(new SideNavItem("Current Stock", "/stock/current"));
        inventory.addItem(new SideNavItem("Below Reorder", "/stock/reorder"));
        nav.addItem(inventory);


        SideNavItem movements = new SideNavItem("Multi-Warehouse Movements");
        movements.setPrefixComponent(VaadinIcon.TRUCK.create());
        movements.addItem(new SideNavItem("Transfers", "/movements/transfers"));
        movements.addItem(new SideNavItem("Frequent Products", "/movements/frequent"));
        movements.addItem(new SideNavItem("No Movement", "/movements/dead"));
        nav.addItem(movements);


        SideNavItem adjustments = new SideNavItem("Adjustments");
        adjustments.setPrefixComponent(VaadinIcon.EDIT.create());
        adjustments.addItem(new SideNavItem("Adjustments", "/adjustments/all"));
        adjustments.addItem(new SideNavItem("Negative Stock", "/adjustments/negative"));
        nav.addItem(adjustments);


        SideNavItem insights = new SideNavItem("Insights");
        insights.setPrefixComponent(VaadinIcon.CHART_LINE.create());
        insights.addItem(new SideNavItem("Dead Stock", "/insights/dead"));
        insights.addItem(new SideNavItem("Received Not Issued", "/insights/pending"));
        nav.addItem(insights);
    }

}
