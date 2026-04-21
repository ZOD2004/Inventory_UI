package com.example.exp;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.editor.Editor;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;

@Route("exp1")
public class Simple1 extends VerticalLayout {

    public Simple1(PersonRepository personRepo) {

        Grid<Person> grid = new Grid<>(Person.class, false);

        Binder<Person> binder = new Binder<>(Person.class);
        Editor<Person> editor = grid.getEditor();
        editor.setBinder(binder);
        editor.setBuffered(true);

        TextField nameField = new TextField();
        binder.forField(nameField)
                .asRequired("Name is required")
                .bind(Person::getName, Person::setName);

        grid.addColumn(Person::getName)
                .setHeader("Name")
                .setEditorComponent(nameField);

        grid.addColumn(Person::getPrice)
                .setHeader("Price");

        grid.addComponentColumn(person -> new UserCard(person))
                .setHeader("Profile");

        grid.addComponentColumn(person -> {
            Button editButton = new Button("Edit");
            editButton.addClickListener(e -> editor.editItem(person));
            return editButton;
        }).setHeader("Actions");

        editor.addSaveListener(event -> {
            Person person = event.getItem();
            personRepo.save(person);
            grid.getDataProvider().refreshItem(person);
            Notification.show("Saved: " + person.getName());
        });

        grid.addItemDoubleClickListener(e ->
                editor.editItem(e.getItem()));

        grid.setItems(personRepo.findAll());

        add(grid);
    }
}