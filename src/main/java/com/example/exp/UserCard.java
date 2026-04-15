package com.example.exp;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
public class UserCard extends Composite<HorizontalLayout> {
    public UserCard(Person user) {
        Avatar avatar = new Avatar(user.getName());
        Span name = new Span(user.getName());
        Span email = new Span(user.getEmail());
        getContent().add(avatar, new VerticalLayout(name, email));
    }
}
