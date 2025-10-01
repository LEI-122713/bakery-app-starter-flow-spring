package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemEditor;

/**
 * Event fired when the price of an {@link OrderItemEditor} changes.
 */
public class PriceChangeEvent extends ComponentEvent<OrderItemEditor> {

	private final int oldValue;
	private final int newValue;

	/**
	 * Creates a new PriceChangeEvent.
	 *
	 * @param component the OrderItemEditor component where the price changed
	 * @param oldValue  the previous price value
	 * @param newValue  the new price value
	 */
	public PriceChangeEvent(OrderItemEditor component, int oldValue, int newValue) {
		super(component, false);
		this.oldValue = oldValue;
		this.newValue = newValue;
	}

	/**
	 * Returns the previous price value.
	 *
	 * @return the old price
	 */
	public int getOldValue() {
		return oldValue;
	}

	/**
	 * Returns the new price value.
	 *
	 * @return the new price
	 */
	public int getNewValue() {
		return newValue;
	}
}
