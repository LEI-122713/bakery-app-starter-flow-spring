package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderItemEditor;

/**
 * Event fired when the comment on an {@link OrderItemEditor} changes.
 */
public class CommentChangeEvent extends ComponentEvent<OrderItemEditor> {

	private final String comment;

	/**
	 * Creates a new CommentChangeEvent.
	 *
	 * @param component the OrderItemEditor component where the comment changed
	 * @param comment   the new comment value
	 */
	public CommentChangeEvent(OrderItemEditor component, String comment) {
		super(component, false);
		this.comment = comment;
	}

	/**
	 * Returns the new comment value.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}
}
