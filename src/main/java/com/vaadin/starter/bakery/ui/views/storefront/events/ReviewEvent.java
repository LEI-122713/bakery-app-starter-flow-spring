package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderEditor;

/**
 * Event fired when an {@link OrderEditor} is reviewed.
 */
public class ReviewEvent extends ComponentEvent<OrderEditor> {

	/**
	 * Creates a new ReviewEvent.
	 *
	 * @param component the OrderEditor component being reviewed
	 */
	public ReviewEvent(OrderEditor component) {
		super(component, false);
	}
}
