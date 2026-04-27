package com.example.ui;

import com.example.entity.Warehouses;
import com.example.service.WarehouseService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "warehouses",layout = MainLayout.class)
public class WarehouseView extends VerticalLayout {

    private final WarehouseService warehouseService;
    private final Grid<Warehouses> grid = new Grid<>();

    public WarehouseView(@Autowired WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
        setSizeFull();

        createGridStructure();
        add(createHeader(), grid);
        updateList();
    }

    private HorizontalLayout createHeader() {
        HorizontalLayout header = new HorizontalLayout();
        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);

        H1 title = new H1("Warehouse Management");

        Button addButton = new Button("Add Warehouse", VaadinIcon.PLUS.create(),
                e -> openWarehouseDialog(new Warehouses()));
        Button refreshButton = new Button(VaadinIcon.REFRESH.create(), e -> updateList());
        HorizontalLayout toolbar = new HorizontalLayout(addButton, refreshButton);
        header.add(title, toolbar);
        return header;
    }

    private void createGridStructure() {
        grid.setSizeFull();
        grid.addColumn(Warehouses::getWarehouseName).setHeader("Name").setSortable(true);
        grid.addColumn(Warehouses::getLocation).setHeader("Location").setSortable(true);
        grid.addColumn(Warehouses::getCapacity).setHeader("Capacity").setSortable(true);
        grid.addItemDoubleClickListener(event -> {
            Warehouses selected = event.getItem();
            openDialog(selected);
        });
    }

    private void openDialog(Warehouses warehouse) {
        Dialog actionDialog = new Dialog();
        actionDialog.setHeaderTitle("Warehouse Options: " + warehouse.getWarehouseName());

        Button editBtn = new Button("Edit Details", VaadinIcon.EDIT.create(), e -> {
            actionDialog.close();
            openWarehouseDialog(warehouse);
        });

        Button deleteBtn = new Button("Delete Warehouse", VaadinIcon.TRASH.create(),
                e -> {
            confirmDialog(warehouse);
            actionDialog.close();
        });
        VerticalLayout layout = new VerticalLayout(editBtn, deleteBtn);
        layout.setAlignItems(Alignment.STRETCH);
        actionDialog.add(layout);
        actionDialog.open();
    }

    private void openWarehouseDialog(Warehouses warehouse) {
        Dialog editDialog = new Dialog();
        editDialog.setHeaderTitle(warehouse.getWarehouseId() == null ? "New Warehouse" : "Edit Warehouse");

        TextField name = new TextField("Warehouse Name");
        name.setValue(warehouse.getWarehouseName() != null ? warehouse.getWarehouseName() : "");

        TextField location = new TextField("Location");
        location.setValue(warehouse.getLocation() != null ? warehouse.getLocation() : "");

        NumberField capacity = new NumberField("Capacity");
        capacity.setValue(warehouse.getCapacity() != null ? warehouse.getCapacity().doubleValue() : 0.0);

        Button save = new Button("Save", e -> {
            warehouse.setWarehouseName(name.getValue());
            warehouse.setLocation(location.getValue());
            warehouse.setCapacity(capacity.getValue().longValue());

            warehouseService.saveWarehouse(warehouse);
            updateList();
            editDialog.close();
        });

        Button cancel = new Button("Cancel", e -> editDialog.close());

        editDialog.getFooter().add(cancel, save);
        editDialog.add(new VerticalLayout(name, location, capacity));
        editDialog.open();
    }

    private void updateList() {
        grid.setItems(warehouseService.getAllWarehouses());
    }

    private void confirmDialog(Warehouses warehouse) {
        Dialog confirmDialog = new Dialog();
        Button deleteButton = new Button("Delete", buttonClickEvent -> {
            warehouseService.deleteWarehouse(warehouse.getWarehouseId());
            updateList();
            confirmDialog.close();
        });
        Button cancelButton = new Button("Cancel", e -> confirmDialog.close());
        confirmDialog.setHeaderTitle("Delete " + warehouse.getWarehouseName() + "?");
        Span span = new Span("Are you sure you want to delete [" +
                warehouse.getWarehouseId() + "]: " +
                warehouse.getWarehouseName() + "?");
        confirmDialog.add(span);
        confirmDialog.getFooter().add(cancelButton, deleteButton);
        confirmDialog.open();
    }
}
