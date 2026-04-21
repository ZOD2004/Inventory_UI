package com.example.exp;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.editor.Editor;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;

@Route("exp3")
public class ProductGridView extends VerticalLayout {

    public ProductGridView(PersonRepository personRepo) {

        Grid<Person> grid = new Grid<>(Person.class, false);

        Editor<Person> editor = grid.getEditor();
        editor.setBuffered(true);
        Binder<Person> binder = new Binder<>(Person.class);
        editor.setBinder(binder);

        TextField nameField = new TextField();
        binder.forField(nameField)
                .asRequired("Name is needed")
                .bind(Person::getName, Person::setName);

        grid.addColumn(Person::getName)
                .setHeader("Name")
                .setEditorComponent(nameField);

        NumberField priceField = new NumberField();
        binder.forField(priceField)
                .bind(
                        person -> person.getPrice().doubleValue(),
                        (person, value) -> person.setPrice(value.longValue())
                );

        grid.addColumn(Person::getPrice)
                .setHeader("Price")
                .setEditorComponent(priceField);

        grid.addComponentColumn(person -> {
            Button editButton = new Button("Edit");
            editButton.addClickListener(e -> {
                if (editor.isOpen()) {
                    editor.cancel();
                }
                editor.editItem(person);
            });
            return editButton;
        });

        editor.addSaveListener(event -> {
            Person updatedPerson = event.getItem();
            personRepo.save(updatedPerson);
            Notification.show("Person Updated!");
        });
        grid.setItems(personRepo.findAll());
        add(grid);
    }
}