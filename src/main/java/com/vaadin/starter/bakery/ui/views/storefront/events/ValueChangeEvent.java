package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemsEditor;

/**
 * Event fired when a value changes within an {@link OrderItemsEditor} component.
 */
public class ValueChangeEvent extends ComponentEvent<OrderItemsEditor> {

	/**
	 * Creates a new ValueChangeEvent.
	 *
	 * @param component the OrderItemsEditor component where the value changed
	 */
	public ValueChangeEvent(OrderItemsEditor component) {
		super(component, false);
	}
}
