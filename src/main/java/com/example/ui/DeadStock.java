package com.example.ui;

import com.example.dto.TransferDto;
import com.example.service.DeadStockService;
import com.example.ui.util.RefreshButton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.data.VaadinSpringDataHelpers;
import org.springframework.data.domain.Pageable;

@Route(value = "/movements/dead",layout = MainLayout.class)
public class DeadStock extends VerticalLayout implements RefreshButton {
    H1 header1;
    Grid<TransferDto>grid;
    DeadStockService deadStockService;
    Button refreshButton;
    public DeadStock(DeadStockService deadStockService){
        this.deadStockService = deadStockService;
        setSizeFull();
        header1 = new H1("Dead Stock");
        add(header1);

        createGridLayout();
        loadGrid();
        refreshButton = createRefreshButton();
        add(refreshButton,grid);
    }

    private void createGridLayout() {
        grid = new Grid<>();
        grid.setSizeFull();
        grid.addColumn(TransferDto::getProductId).setHeader("Product ID");
        grid.addColumn(TransferDto::getProductName).setHeader("Product Name");
    }

    @Override
    public void loadGrid() {
        grid.setItems(query -> {
            Pageable pageable = VaadinSpringDataHelpers.toSpringPageRequest(query);
            return deadStockService.getDeadStock(pageable).stream();
        });
    }

    @Override
    public Button createRefreshButton() {
        return RefreshButton.super.createRefreshButton();
    }
}
