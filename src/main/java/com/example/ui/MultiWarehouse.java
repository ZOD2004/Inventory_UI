package com.example.ui;

import com.example.dto.MultiWarehouseDto;
import com.example.service.CurrentStockService;
import com.example.ui.util.RefreshButton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.data.VaadinSpringDataHelpers;
import org.springframework.data.domain.Pageable;

@Route(value = "stock/multi-warehouse", layout = MainLayout.class)
@PageTitle("Multi Warehouse Products")
public class MultiWarehouse extends VerticalLayout implements RefreshButton {

    private final CurrentStockService currentStockService;

    private Grid<MultiWarehouseDto> grid = new Grid<>();
    private Button refreshBtn;

    public MultiWarehouse(CurrentStockService currentStockService) {
        this.currentStockService = currentStockService;

        setSizeFull();

        H1 header = new H1("Products in Multiple Warehouses");

        refreshBtn = createRefreshButton();

        HorizontalLayout toolbar = new HorizontalLayout(refreshBtn);
        toolbar.setWidthFull();
        toolbar.setJustifyContentMode(JustifyContentMode.END);

        configureGrid();

        add(header, toolbar, grid);

        loadGrid();
    }

    private void configureGrid() {
        grid.setSizeFull();

        grid.addColumn(MultiWarehouseDto::getProductId)
                .setHeader("Product ID")
                .setAutoWidth(true);

        grid.addColumn(MultiWarehouseDto::getProductName)
                .setHeader("Product Name")
                .setAutoWidth(true);

        grid.addColumn(MultiWarehouseDto::getActiveWarehouses)
                .setHeader("Warehouses Count")
                .setAutoWidth(true);

        grid.addColumn(MultiWarehouseDto::getTotalStock)
                .setHeader("Total Stock")
                .setAutoWidth(true);

        grid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
    }

    @Override
    public void loadGrid() {
        grid.setItems(query -> {
            Pageable pageable = VaadinSpringDataHelpers.toSpringPageRequest(query);
            return currentStockService
                    .getMultiWarehouseProducts(pageable)
                    .stream();
        });
    }
}
