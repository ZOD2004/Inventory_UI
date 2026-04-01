package com.example.ui;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;

public class MainLayout extends AppLayout {
    private SideNav nav;
    public MainLayout(){
        nav = new SideNav();
        createSideNav();
        addToDrawer(nav);
        H1 title = new H1("Inventory System");
        title.getStyle()
                .set("font-size", "var(--lumo-font-size-l)")
                .set("margin", "0 var(--lumo-space-m)");
        addToNavbar(new DrawerToggle(),title);
    }
    private void createSideNav() {

        SideNavItem dashboard = new SideNavItem("Dashboard", "/dashboard", VaadinIcon.DASHBOARD.create());
        nav.addItem(dashboard);

        SideNavItem inventory = new SideNavItem("Inventory");
        inventory.setPrefixComponent(VaadinIcon.PACKAGE.create());
        inventory.addItem(new SideNavItem("Current Stock", "/stock/current"));
        nav.addItem(inventory);


        SideNavItem movements = new SideNavItem("Multi-Warehouse Movements");
        movements.setPrefixComponent(VaadinIcon.TRUCK.create());
        movements.addItem(new SideNavItem("Transfers", "/movements/transfers"));
        movements.addItem(new SideNavItem("Frequent Products", "/movements/frequent"));
        movements.addItem(new SideNavItem("No Movement", "/movements/dead"));
        nav.addItem(movements);


        SideNavItem adjustments = new SideNavItem("Adjustments");
        adjustments.setPrefixComponent(VaadinIcon.EDIT.create());
        adjustments.addItem(new SideNavItem("Adjustments", "/adjustments/all"));
        adjustments.addItem(new SideNavItem("Negative Stock", "/adjustments/negative"));
        nav.addItem(adjustments);


        SideNavItem insights = new SideNavItem("Insights");
        insights.setPrefixComponent(VaadinIcon.CHART_LINE.create());
        insights.addItem(new SideNavItem("Dead Stock", "/insights/dead"));
        insights.addItem(new SideNavItem("Received Not Issued", "/insights/pending"));
        nav.addItem(insights);
    }
}
