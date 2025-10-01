package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.backend.data.entity.Product;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemEditor;

/**
 * Event fired when the product in an {@link OrderItemEditor} changes.
 */
public class ProductChangeEvent extends ComponentEvent<OrderItemEditor> {

	private final Product product;

	/**
	 * Creates a new ProductChangeEvent.
	 *
	 * @param component the OrderItemEditor component where the product changed
	 * @param product   the new product
	 */
	public ProductChangeEvent(OrderItemEditor component, Product product) {
		super(component, false);
		this.product = product;
	}

	/**
	 * Returns the new product associated with the event.
	 *
	 * @return the product
	 */
	public Product getProduct() {
		return product;
	}
}
