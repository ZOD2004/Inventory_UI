package com.example.ui;

import com.example.dto.TransferDto;
import com.example.service.WarehouseTransferService;
import com.example.ui.util.RefreshButton;
import com.example.ui.util.ToggleButton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.data.VaadinSpringDataHelpers;
import org.springframework.data.domain.Pageable;

@PageTitle("WareHouse Transfer")
@Route(value = "/movements/transfers",layout = MainLayout.class)
public class WarehouseTransfer extends VerticalLayout implements RefreshButton, ToggleButton {

    NumberField searchField;
    Integer currentSearchValue = null;

    Button refreshButton;

    H1 header1;

    H3 header3;
    Grid<TransferDto>grid = new Grid<>();

    RadioButtonGroup<String> transferMode;
    String MODE_TRANSFERRED = "Show Transferred";
    String MODE_NON_TRANSFERRED = "Show Non-Transferred";


    WarehouseTransferService warehouseTransferService;

    public WarehouseTransfer(WarehouseTransferService warehouseTransferService) {
        this.warehouseTransferService = warehouseTransferService;
        setSizeFull();
        add(header1 = new H1("Transfer Details "));
        createGridStructure();
        createRadioGroup();
        createSearchField();
        createHeaderLine();


        refreshButton = createRefreshButton();
        HorizontalLayout toolbar = new HorizontalLayout(searchField, transferMode, refreshButton);
        toolbar.setWidthFull();
        toolbar.setVerticalComponentAlignment(Alignment.END, searchField, transferMode, refreshButton);
        toolbar.setJustifyContentMode(JustifyContentMode.BETWEEN);

        add(header3, toolbar, grid);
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

    @Override
    public void createHeaderLine() {
        if (header3 == null) header3 = new H3();
        boolean isNonTransferred = transferMode.getValue().equals(MODE_NON_TRANSFERRED);
        String daysText ="All time transfer details";
        if(searchField.getValue() == null || currentSearchValue == null){
            header3.setText(daysText);
        }
        else if(isNonTransferred) {
            header3.setText("Non Transferred products in last " + currentSearchValue + " days");
        } else{
            header3.setText("Transfers in last " + currentSearchValue + " days");
        }
    }

    private void createSearchField() {
        searchField = new NumberField();
        searchField.setTooltipText("Search using number of days eg:30 will be for past 30 days");
        searchField.setPlaceholder("Search using number");
        searchField.setValueChangeMode(ValueChangeMode.EAGER);

//        searchField.addInputListener(inputEvent -> {
//            if(inputEvent != null){
//                System.out.println(inputEvent.toString()+"\n\n\n\n\n\n");
//                Double value = searchField.getValue();
//                currentSearchValue = (value == null) ? 30 : value.intValue();
//                createHeaderLine();
//                loadGrid();
//            }
//        });

        searchField.addValueChangeListener(list->{
            if(list != null){
                Double value = searchField.getValue();
                currentSearchValue = (value == null)?null:value.intValue();
                createHeaderLine();
                loadGrid();
            }
        });
    }


    private void createRadioGroup() {
        transferMode = new RadioButtonGroup<>();
        transferMode.setLabel("View Mode");
        transferMode.setItems(MODE_TRANSFERRED, MODE_NON_TRANSFERRED);

        transferMode.setValue(MODE_TRANSFERRED);

        transferMode.addValueChangeListener(event -> {
            createHeaderLine();
            loadGrid();
        });
    }

    @Override
    public void loadGrid() {
        grid.removeAllColumns();
        boolean isNonTransferred = transferMode.getValue().equals(MODE_NON_TRANSFERRED);

        if (isNonTransferred) {
            grid.addColumn(TransferDto::getProductId).setHeader("Product ID");
            grid.addColumn(TransferDto::getProductName).setHeader("Product Name");

            grid.setItems(query -> {
                Pageable pageable = VaadinSpringDataHelpers.toSpringPageRequest(query);
                // fetch call back and count all back
                return warehouseTransferService
                        .getNonTransferredProducts(pageable,currentSearchValue)
                        .stream();
            });
        } else {
            createGridStructure();
            grid.setItems(query -> {
                Pageable pageable = VaadinSpringDataHelpers.toSpringPageRequest(query);
                return warehouseTransferService
                        .getTransferGrid(pageable,currentSearchValue)
                        .stream();
            });
        }
    }
}
