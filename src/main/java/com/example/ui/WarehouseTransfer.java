package com.example.ui;

import com.example.dto.TransferDto;
import com.example.service.WarehouseTransferService;
import com.example.ui.util.RefreshBotton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.data.VaadinSpringDataHelpers;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

@PageTitle("WareHouse Transfer")
@Route(value = "/movements/transfers",layout = MainLayout.class)
public class WarehouseTransfer extends VerticalLayout implements RefreshBotton {

    NumberField searchField;
    int currentSearchValue = 30;

    Button refreshButton;
    H1 header1;
    Grid<TransferDto>grid = new Grid<>();

    WarehouseTransferService warehouseTransferService;

    public WarehouseTransfer(WarehouseTransferService warehouseTransferService){
        this.warehouseTransferService = warehouseTransferService;
        setSizeFull();
        createHeaderLine();
        createGridStructure();
        createSearchField();

        refreshButton = createRefreshButton();

        HorizontalLayout toolbar = new HorizontalLayout(searchField, refreshButton);
        toolbar.setWidthFull();
        toolbar.setJustifyContentMode(JustifyContentMode.BETWEEN);


        add(header1, toolbar, grid);
        loadGrid();

    }

    private void createGridStructure() {
        grid.setSizeFull();
        grid.addColumn(TransferDto::getSourceWarehouse)
                .setHeader("SourceWarehouse");
        grid.addColumn(TransferDto::getDestinationWarehouse)
                .setHeader("DestinationWarehouse");
        grid.addColumn(TransferDto::getProductName)
                .setHeader("ProductName");
        grid.addColumn(TransferDto::getQuantity)
                .setHeader("Quantity")
                .setSortProperty("quantity");
        grid.addColumn(TransferDto::getMovementDate)
                .setHeader("Date")
                .setSortProperty("movementDate");
    }

    private void createHeaderLine() {
        if (header1 == null) {
            header1 = new H1();
        }
        header1.setText("Transfer on last " + currentSearchValue + " days");
    }

    private void createSearchField() {
        searchField = new NumberField();
        searchField.setPlaceholder("Search using number");
        searchField.addValueChangeListener(inputEvent -> {
            if(inputEvent != null){
                currentSearchValue =inputEvent.getValue().intValue();
                createHeaderLine();
                loadGrid();
            }
        });
    }

    @Override
    public void loadGrid() {
        grid.setItems(query -> {
            Pageable pageable = VaadinSpringDataHelpers.toSpringPageRequest(query);
            return warehouseTransferService
                    .getTransferGrid(pageable,currentSearchValue)
                    .stream();
        });

    }
}
