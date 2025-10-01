package com.vaadin.starter.bakery.ui.events;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;

/**
 * Event representing a cancellation action triggered in a UI component.
 * <p>
 * This event can be fired by components when a user cancels an operation,
 * such as closing a dialog or aborting a form submission.
 */
public class CancelEvent extends ComponentEvent<Component> {

	/**
	 * Creates a new {@link CancelEvent}.
	 *
	 * @param source     the component that fired the event
	 * @param fromClient {@code true} if the event originated from the client side, {@code false} if from the server
	 */
	public CancelEvent(Component source, boolean fromClient) {
		super(source, fromClient);
	}
}
