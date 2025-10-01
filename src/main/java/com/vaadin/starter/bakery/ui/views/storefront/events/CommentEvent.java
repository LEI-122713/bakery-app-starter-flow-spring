package com.vaadin.starter.bakery.ui.views.storefront.events;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderDetails;

/**
 * Event fired when a comment is added or modified in an {@link OrderDetails} component.
 */
public class CommentEvent extends ComponentEvent<OrderDetails> {

	private final Long orderId;
	private final String message;

	/**
	 * Creates a new CommentEvent.
	 *
	 * @param component the OrderDetails component where the comment occurred
	 * @param orderId   the ID of the order associated with the comment
	 * @param message   the comment message
	 */
	public CommentEvent(OrderDetails component, Long orderId, String message) {
		super(component, false);
		this.orderId = orderId;
		this.message = message;
	}

	/**
	 * Returns the ID of the order associated with the comment.
	 *
	 * @return the order ID
	 */
	public Long getOrderId() {
		return orderId;
	}

	/**
	 * Returns the comment message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}
}
