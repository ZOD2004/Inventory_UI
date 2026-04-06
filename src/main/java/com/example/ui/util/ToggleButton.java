package com.example.ui.util;

import com.vaadin.flow.component.checkbox.Checkbox;

public interface ToggleButton {
    void loadGrid();
    void createHeaderLine();
    public default Checkbox createToggle() {
        Checkbox showNonTransferred = new Checkbox("Show non-transferred products");

        showNonTransferred.addValueChangeListener(event -> {
            loadGrid();
            createHeaderLine();
        });
        return showNonTransferred;
    }
}
