package com.example.exp;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLink;

public class MainLayout extends AppLayout {
    public MainLayout() {
        H1 logo = new H1("My Spring App");
        addToNavbar(new DrawerToggle(), logo);

        VerticalLayout sideMenu = new VerticalLayout(
                new RouterLink("Home", HomeView.class)
        );
        addToDrawer(sideMenu);
    }
}
