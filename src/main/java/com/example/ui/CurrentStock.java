package com.example.ui;

import com.example.dto.InventoryNode;
import com.example.dto.projection.ProductReorderNode;
import com.example.service.CurrentStockService;
import com.example.ui.util.RefreshButton;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Route(value = "stock/current", layout = MainLayout.class)
@PageTitle("Current-Stocks")
@CssImport("./themes/my-theme/styles.css")
public class CurrentStock extends VerticalLayout implements RefreshButton{

    TreeGrid<InventoryNode>treeGrid = new TreeGrid<>();
    Map<Long, InventoryNode> warehouseMap = new LinkedHashMap<>();
    List<Object[]> resultList;
    Map<String,Long> reorderMap = new LinkedHashMap<>();
    Button refreshBtn;

    @Autowired
    private CurrentStockService currentStockService;

    public CurrentStock(CurrentStockService currentStockService){
        this.currentStockService = currentStockService;
        add(new H1("currentStock"));

        refreshBtn = createRefreshButton();
        HorizontalLayout header = new HorizontalLayout(refreshBtn);
        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.END);
        add(header);
        createTreeGrid();
        loadGrid();
        add(treeGrid);
    }

    public void loadGrid() {
        warehouseMap.clear();
        reorderMap.clear();

        List<ProductReorderNode> totalReorder = currentStockService.getReorderQuantity();
        for (ProductReorderNode node : totalReorder) {
            String key = node.getWarehouseId()+"-"+node.getProductId();
            reorderMap.put(key, node.getReorderQuantity());
        }

        resultList = currentStockService.getWarehouseInventory();

        for (Object[] row : resultList) {

            Long wId = ((Number) row[0]).longValue();
            String wName = (String) row[1];
            Long pId = ((Number) row[2]).longValue();
            String pName = (String) row[3];
            Number stockNum = (Number) row[4];
            Long stock = stockNum != null ? stockNum.longValue() : 0L;
            Long sqUnit = ((Number) row[5]).longValue();
            Long capacity = ((Number) row[6]).longValue();

            InventoryNode warehouseNode = warehouseMap.computeIfAbsent(wId, id -> {
                InventoryNode w = new InventoryNode();
                w.setWarehouseId(id);
                w.setWarehouseName(wName);
                w.setWarehouseCap(capacity);
                w.setTotalOccupied(0L);
                w.setIsWarehouse(true);
                return w;
            });

            Long productSpace = stock * sqUnit;
            warehouseNode.setTotalOccupied(warehouseNode.getTotalOccupied() + productSpace);


            InventoryNode productNode = new InventoryNode();
            productNode.setProductId(pId);
            productNode.setWarehouseId(wId);
            productNode.setProductName(pName);
            productNode.setCurrentStock(stock);
            productNode.setIsWarehouse(false);

            warehouseNode.getChildren().add(productNode);
        }
        setColorToTreeGridChild();
        treeGrid.setItems(
                warehouseMap.values(),
                InventoryNode::getChildren
        );

    }

    private void setColorToTreeGridChild() {
        treeGrid.setPartNameGenerator(node -> {
            if (node.getIsWarehouse()) {
                return null;
            }
            String key = node.getWarehouseId()+"-"+node.getProductId();
            Long reorderPoint = reorderMap.get(key);
            Long stock = node.getCurrentStock();

            if (reorderPoint == null) return "status-red";

            if (stock < reorderPoint || stock == 0) {
                return "status-red";
            } else if (stock >= reorderPoint + 10) {
                return "status-green";
            } else {
                return "status-yellow";
            }
        });
    }

    private void createTreeGrid() {
        treeGrid.addHierarchyColumn(node ->
                node.getIsWarehouse() ? node.getWarehouseName() : node.getProductName()
        ).setHeader("Name");

        treeGrid.addColumn(node->{
                    if(node.getIsWarehouse()){
                        return node.getTotalOccupied() + " / " + node.getWarehouseCap();
                    }
                    else{
                        return String.valueOf(node.getCurrentStock());
                    }
                })
                .setHeader("Capacity / Stock")
                .setSortable(true)
                .setComparator((node1, node2) -> {
                    if (node1.getIsWarehouse() && node2.getIsWarehouse()) {
                        return node1.getTotalOccupied().compareTo(node2.getTotalOccupied());
                    } else {
                        return node1.getCurrentStock().compareTo(node2.getCurrentStock());
                    }
                });
        treeGrid.addThemeVariants(GridVariant.AURA_ROW_STRIPES);
    }

}
