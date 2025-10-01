package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;

/**
 * Event fired when a generic component is edited.
 */
public class EditEvent extends ComponentEvent<Component> {

	/**
	 * Creates a new EditEvent.
	 *
	 * @param source the component that was edited
	 */
	public EditEvent(Component source) {
		super(source, false);
	}
}
