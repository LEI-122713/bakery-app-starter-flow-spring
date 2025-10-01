package com.vaadin.starter.bakery.ui.events;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;

/**
 * Event representing a validation failure in a UI component.
 * <p>
 * This event can be fired when a user input fails validation,
 * such as entering incorrect form data or violating business rules.
 */
public class ValidationFailedEvent extends ComponentEvent<Component> {

	/**
	 * Creates a new {@link ValidationFailedEvent}.
	 * <p>
	 * This event is always considered to originate from the server.
	 *
	 * @param source the component that fired the event
	 */
	public ValidationFailedEvent(Component source) {
		super(source, false);
	}
}
