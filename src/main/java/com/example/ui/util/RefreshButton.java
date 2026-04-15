package com.example.ui.util;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

import java.time.LocalDateTime;
import java.util.logging.Logger;

public interface RefreshButton {

    Logger logger = Logger.getLogger(RefreshButton.class.getName());

    void loadGrid();

    default Button createRefreshButton() {
        Button refreshButton = new Button(new Icon(VaadinIcon.REFRESH));
        refreshButton.getStyle().set("align-self", "flex-end");
        refreshButton.getStyle().setBorderRadius("40px");
        LocalDateTime lastUpdated = LocalDateTime.now();
        refreshButton.setText("LastUpdated : "+lastUpdated);
        refreshButton.addClickListener(event -> {
            System.out.println("Refresh button clicked!");
            logger.info("Refresh button clicked!");
            refreshButton.setText("LastUpdated : "+LocalDateTime.now());
            loadGrid();
        });
        return refreshButton;
    }
}
