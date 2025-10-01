package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemsEditor;

/**
 * Event fired when the total price of an {@link OrderItemsEditor} changes.
 */
public class TotalPriceChangeEvent extends ComponentEvent<OrderItemsEditor> {

	private final Integer totalPrice;

	/**
	 * Creates a new TotalPriceChangeEvent.
	 *
	 * @param component  the OrderItemsEditor component where the total price changed
	 * @param totalPrice the new total price
	 */
	public TotalPriceChangeEvent(OrderItemsEditor component, Integer totalPrice) {
		super(component, false);
		this.totalPrice = totalPrice;
	}

	/**
	 * Returns the new total price.
	 *
	 * @return the total price
	 */
	public Integer getTotalPrice() {
		return totalPrice;
	}
}
