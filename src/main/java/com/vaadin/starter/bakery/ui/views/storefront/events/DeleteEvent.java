package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemEditor;

/**
 * Event fired when an {@link OrderItemEditor} is deleted.
 */
public class DeleteEvent extends ComponentEvent<OrderItemEditor> {

	/**
	 * Creates a new DeleteEvent.
	 *
	 * @param component the OrderItemEditor component that was deleted
	 */
	public DeleteEvent(OrderItemEditor component) {
		super(component, false);
	}
}
