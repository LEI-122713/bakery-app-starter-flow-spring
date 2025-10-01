package com.vaadin.starter.bakery.ui.events;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;

/**
 * Event representing a deletion action triggered in a UI component.
 * <p>
 * This event can be fired by components when a user requests to delete an item,
 * such as removing an entry from a grid or deleting a record from a form.
 */
public class DeleteEvent extends ComponentEvent<Component> {

	/**
	 * Creates a new {@link DeleteEvent}.
	 *
	 * @param source     the component that fired the event
	 * @param fromClient {@code true} if the event originated from the client side, {@code false} if from the server
	 */
	public DeleteEvent(Component source, boolean fromClient) {
		super(source, fromClient);
	}
}
