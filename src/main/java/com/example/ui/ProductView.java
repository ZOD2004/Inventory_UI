package com.example.ui;

import com.example.entity.Products;
import com.example.entity.ProductCategories;
import com.example.entity.UnitsOfMeasure;
import com.example.service.ProductService;
import com.example.service.CategoryService;
import com.example.service.UnitService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;

@Route("products")
public class ProductView extends VerticalLayout {

    private ProductService productService;
    private CategoryService categoryService;
    private UnitService unitService;

    private final Grid<Products> grid = new Grid<>(Products.class, false);

    public ProductView(ProductService productService,
                       CategoryService categoryService,
                       UnitService unitService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.unitService = unitService;

        setSizeFull();
        configureGrid();

        add(createHeader(), grid);
        updateList();
    }

    private HorizontalLayout createHeader() {
        HorizontalLayout header = new HorizontalLayout();
        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);

        H2 title = new H2("Product Inventory");
        title.getStyle().set("margin", "0");

        Button addButton = new Button("Add Product", VaadinIcon.PLUS.create(),
                e -> openEditDialog(new Products()));
        addButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button refreshButton = new Button(VaadinIcon.REFRESH.create(), e -> updateList());

        HorizontalLayout toolbar = new HorizontalLayout(addButton, refreshButton);
        header.add(title, toolbar);
        return header;
    }

    private void configureGrid() {
        grid.setSizeFull();
        grid.addColumn(Products::getProductName).setHeader("Product Name").setSortable(true);
        grid.addColumn(p -> p.getCategory() != null ? p.getCategory().getCategoryName() : "-").setHeader("Category");
        grid.addColumn(Products::getPrice).setHeader("Price").setSortable(true);
        grid.addColumn(Products::getReorderQuantity).setHeader("Reorder Qty");
        grid.addColumn(Products::getExpDate).setHeader("Expiry Date");

        grid.addItemDoubleClickListener(event -> openOptionsDialog(event.getItem()));
    }

    private void openOptionsDialog(Products product) {
        Dialog actionDialog = new Dialog();
        actionDialog.setHeaderTitle("Options: " + product.getProductName());

        Button editBtn = new Button("Edit Product", VaadinIcon.EDIT.create(), e -> {
            actionDialog.close();
            openEditDialog(product);
        });
        editBtn.addThemeVariants(ButtonVariant.LUMO_CONTRAST);

        Button deleteBtn = new Button("Delete Product", VaadinIcon.TRASH.create(), e -> {
            actionDialog.close();
            openConfirmDelete(product);
        });
        deleteBtn.addThemeVariants(ButtonVariant.LUMO_ERROR);

        VerticalLayout layout = new VerticalLayout(editBtn, deleteBtn);
        layout.setAlignItems(Alignment.STRETCH);

        actionDialog.add(layout);
        actionDialog.open();
    }

    private void openEditDialog(Products product) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(product.getProductId() == null ? "Add New Product" : "Edit Product");

        TextField nameField = new TextField("Product Name");
        nameField.setValue(product.getProductName() != null ? product.getProductName() : "");

        DatePicker mfgDate = new DatePicker("Manufactured Date");
        mfgDate.setValue(product.getManufacturedDate());

        DatePicker expDate = new DatePicker("Expiry Date");
        expDate.setValue(product.getExpDate());

        NumberField priceField = new NumberField("Price");
        priceField.setValue(product.getPrice() != null ? product.getPrice().doubleValue() : 0.0);

        ComboBox<ProductCategories> categoryCombo = new ComboBox<>("Category");
        categoryCombo.setItems(categoryService.findAll());
        categoryCombo.setItemLabelGenerator(ProductCategories::getCategoryName);
        categoryCombo.setValue(product.getCategory());

        ComboBox<UnitsOfMeasure> unitCombo = new ComboBox<>("Unit");
        unitCombo.setItems(unitService.findAll());
        unitCombo.setItemLabelGenerator(UnitsOfMeasure::getMeasurementUnit);
        unitCombo.setValue(product.getUnit());

        Button save = new Button("Save", e -> {
            product.setProductName(nameField.getValue());
            product.setManufacturedDate(mfgDate.getValue());
            product.setExpDate(expDate.getValue());
            product.setPrice(priceField.getValue().longValue());
            product.setCategory(categoryCombo.getValue());
            product.setUnit(unitCombo.getValue());

            productService.saveProduct(product);
            updateList();
            dialog.close();
        });
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancel = new Button("Cancel", e -> dialog.close());

        dialog.getFooter().add(cancel, save);
        dialog.add(new VerticalLayout(nameField, categoryCombo, unitCombo, mfgDate, expDate, priceField));
        dialog.open();
    }

    private void openConfirmDelete(Products product) {
        Dialog confirm = new Dialog();
        confirm.setHeaderTitle("Confirm Delete");

        confirm.add(new Span("Are you sure you want to delete " + product.getProductName() + "?"));

        Button delete = new Button("Delete", e -> {
            productService.deleteProduct(product.getProductId());
            updateList();
            confirm.close();
        });
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_PRIMARY);

        Button cancel = new Button("Cancel", e -> confirm.close());

        confirm.getFooter().add(cancel, delete);
        confirm.open(); // Don't forget .open()!
    }

    private void updateList() {
        grid.setItems(productService.getAllProducts());
    }
}