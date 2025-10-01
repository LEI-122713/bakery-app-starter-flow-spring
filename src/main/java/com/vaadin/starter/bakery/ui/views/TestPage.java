package com.vaadin.starter.bakery.ui.views;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.starter.bakery.ui.components.GridComponent;

/**
 * A simple test page to display a {@link GridComponent} inside a vertical layout.
 */
@Route("test")
class TestPage extends VerticalLayout {

    @Autowired
    private GridComponent grid;

    /**
     * Initializes the view by adding the grid component to the layout.
     */
    @PostConstruct
    public void init() {
        add(grid);
    }
}
