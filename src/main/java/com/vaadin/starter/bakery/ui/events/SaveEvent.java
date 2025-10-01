package com.vaadin.starter.bakery.ui.events;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;

/**
 * Event representing a save action triggered in a UI component.
 * <p>
 * This event can be fired by components when a user saves data,
 * such as submitting a form or persisting changes to an entity.
 */
public class SaveEvent extends ComponentEvent<Component> {

	/**
	 * Creates a new {@link SaveEvent}.
	 *
	 * @param source     the component that fired the event
	 * @param fromClient {@code true} if the event originated from the client side, {@code false} if from the server
	 */
	public SaveEvent(Component source, boolean fromClient) {
		super(source, fromClient);
	}
}
