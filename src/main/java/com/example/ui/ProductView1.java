package com.example.ui;


import com.example.entity.ProductCategories;
import com.example.entity.Products;
import com.example.entity.UnitsOfMeasure;
import com.example.service.CategoryService;
import com.example.service.ProductService;
import com.example.service.UnitService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.Route;

@Route("products1")
public class ProductView1 extends VerticalLayout {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final UnitService unitService;

    private final Grid<Products> grid = new Grid<>(Products.class, false);

    public ProductView1(ProductService productService,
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

        Button refreshButton = new Button(VaadinIcon.REFRESH.create(), e -> updateList());
        HorizontalLayout toolbar = new HorizontalLayout(addButton, refreshButton);
        header.add(title, toolbar);
        return header;
    }

    private void configureGrid() {
        grid.setSizeFull();
        grid.addColumn(Products::getProductName).setHeader("Product Name").setSortable(true);

        grid.addColumn(p -> p.getCategory() != null ? p.getCategory().getCategoryName() : "-")
                .setHeader("Category");
        grid.addColumn(p -> p.getUnit() != null ? p.getUnit().getMeasurementUnit() : "-")
                .setHeader("Unit");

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

        Button deleteBtn = new Button("Delete Product", VaadinIcon.TRASH.create(), e -> {
            actionDialog.close();
            openConfirmDelete(product);
        });

        VerticalLayout layout = new VerticalLayout(editBtn, deleteBtn);
        layout.setAlignItems(Alignment.STRETCH);

        actionDialog.add(layout);
        actionDialog.open();
    }

    private void openEditDialog(Products product) {
        Dialog dialog = new Dialog();
        boolean newProduct;
        newProduct= product.getProductId() == null;
        dialog.setHeaderTitle(newProduct ? "Add New Product" : "Edit Product");

        Binder<Products> binder = new Binder<>(Products.class);

        TextField nameField = new TextField("Product Name");
        DatePicker mfgDate = new DatePicker("Manufactured Date");
        DatePicker expDate = new DatePicker("Expiry Date");
        NumberField priceField = new NumberField("Price");
        NumberField reorderQtyField = new NumberField("Reorder Quantity");

        ComboBox<ProductCategories> categoryCombo = new ComboBox<>("Category");
        categoryCombo.setItems(categoryService.findAll());
        categoryCombo.setItemLabelGenerator(ProductCategories::getCategoryName);

        ComboBox<UnitsOfMeasure> unitCombo = new ComboBox<>("Unit");
        unitCombo.setItems(unitService.findAll());
        unitCombo.setItemLabelGenerator(UnitsOfMeasure::getMeasurementUnit);
        binder.forField(nameField)
                .asRequired("Name is required")
                .bind(e->{
                    if(newProduct){
                        return "";
                    }
                    return product.getProductName();

                }, Products::setProductName);

        binder.forField(priceField)
                .withConverter(Double::longValue, Long::doubleValue)
                .bind(p->{
                    if(newProduct){
                        return 0L;
                    }
                    else{
                        return p.getPrice();
                    }
                }, Products::setPrice);

//        binder.forField(reorderQtyField)
//                .withConverter(Double::longValue, Long::doubleValue)
//                .bind(p->{
//                    if(newProduct){
//                        return 0L;
//                    }
//                    else{
//                        return p.getReorderQuantity();
//                    }
//                }, Products::setReorderQuantity);
//
//        binder.bind(mfgDate, p->{
//            if(newProduct){
//                return ;
//            }
//            else{
//                return p.getManufacturedDate();
//            }
//        }, Products::setManufacturedDate);
//        binder.bind(expDate,
//                p->{
//                    if(newProduct){
//
//                    }
//                    else{
//                        return p.getExpDate();
//                    }
//                }, Products::setExpDate);
//        binder.bind(categoryCombo,p->{
//            if(newProduct){
//                return "-";
//            }
//            else{
//                return p.getCategory();
//            }
//        }, Products::setCategory);
//        binder.bind(unitCombo, p->{
//            if(newProduct){
//                return ;
//            }
//            else{
//                return p.getUnit();
//            }
//        }, Products::setUnit);

        binder.readBean(product);

        Button save = new Button("Save", e -> {
            try {
                binder.writeBean(product);
                productService.saveProduct(product);
                updateList();
                dialog.close();
                Notification.show("Saved successfully");
            } catch (ValidationException ex) {
                Notification.show("Please fix the errors below");
            }
        });

        Button cancel = new Button("Cancel", e -> dialog.close());



        VerticalLayout formLayout = new VerticalLayout(nameField, categoryCombo, unitCombo, mfgDate, expDate, priceField, reorderQtyField);
        formLayout.setSpacing(false);
        formLayout.setPadding(false);
        formLayout.setAlignItems(Alignment.STRETCH);

        dialog.add(formLayout);
        dialog.getFooter().add(cancel, save);
        dialog.open();
    }

    private void openConfirmDelete(Products product) {
        Dialog confirm = new Dialog();
        confirm.setHeaderTitle("Confirm Delete");
        confirm.add(new Paragraph("Are you sure you want to delete " + product.getProductName() + "?"));

        Button delete = new Button("Delete", e -> {
            productService.deleteProduct(product.getProductId());
            updateList();
            confirm.close();
        });

        confirm.getFooter().add(new Button("Cancel", e -> confirm.close()), delete);
        confirm.open();
    }

    private void updateList() {
        grid.setItems(productService.getAllProducts());
    }
}