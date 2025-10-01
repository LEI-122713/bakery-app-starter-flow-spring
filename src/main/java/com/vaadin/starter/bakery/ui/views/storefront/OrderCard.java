package com.vaadin.starter.bakery.ui.views.storefront;

import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.HOUR_FORMATTER;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.MONTH_AND_DAY_FORMATTER;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.SHORT_DAY_FORMATTER;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.WEEKDAY_FULLNAME_FORMATTER;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.WEEK_OF_YEAR_FIELD;

import java.time.LocalDate;
import java.util.List;

import com.vaadin.flow.data.renderer.LitRenderer;
import com.vaadin.starter.bakery.backend.data.entity.Order;
import com.vaadin.starter.bakery.backend.data.entity.OrderItem;
import com.vaadin.starter.bakery.backend.data.entity.OrderSummary;

/**
 * Helper class to create LitRenderer templates for displaying order cards in Storefront and Dashboard grids.
 * <p>
 * Uses LitRenderer instead of ComponentRenderer to optimize CPU and memory usage.
 * Provides optional header support for visually grouping orders by date or week.
 */
public class OrderCard {

	/**
	 * Returns a LitRenderer template for an {@link Order}.
	 *
	 * @return a LitRenderer for displaying order cards
	 */
	public static LitRenderer<Order> getTemplate() {
		return LitRenderer.of(
				"<order-card"
						+ "  .header='${item.header}'"
						+ "  .orderCard='${item.orderCard}'"
						+ "  @card-click='${cardClick}'>"
						+ "</order-card>");
	}

	/**
	 * Factory method to create an {@link OrderCard} from an {@link OrderSummary}.
	 *
	 * @param order the order summary
	 * @return an OrderCard instance
	 */
	public static OrderCard create(OrderSummary order) {
		return new OrderCard(order);
	}

	private boolean recent, inWeek;
	private final OrderSummary order;

	/**
	 * Constructs an OrderCard based on the given {@link OrderSummary}.
	 * Determines if the order is recent (today or yesterday) or in the current week.
	 *
	 * @param order the order summary
	 */
	public OrderCard(OrderSummary order) {
		this.order = order;
		LocalDate now = LocalDate.now();
		LocalDate date = order.getDueDate();
		recent = date.equals(now) || date.equals(now.minusDays(1));
		inWeek = !recent && now.getYear() == date.getYear() && now.get(WEEK_OF_YEAR_FIELD) == date.get(WEEK_OF_YEAR_FIELD);
	}

	/**
	 * Returns the pickup location name if the order is recent or in the current week.
	 *
	 * @return the pickup location name or null
	 */
	public String getPlace() {
		return recent || inWeek ? order.getPickupLocation().getName() : null;
	}

	/**
	 * Returns the formatted time for recent orders.
	 *
	 * @return the order time or null
	 */
	public String getTime() {
		return recent ? HOUR_FORMATTER.format(order.getDueTime()) : null;
	}

	/**
	 * Returns the short day format for orders in the current week.
	 *
	 * @return the short day string or null
	 */
	public String getShortDay() {
		return inWeek ? SHORT_DAY_FORMATTER.format(order.getDueDate()) : null;
	}

	/**
	 * Returns the secondary time for orders in the current week.
	 *
	 * @return the secondary time string or null
	 */
	public String getSecondaryTime() {
		return inWeek ? HOUR_FORMATTER.format(order.getDueTime()) : null;
	}

	/**
	 * Returns the month and day formatted for older orders.
	 *
	 * @return the formatted month and day or null
	 */
	public String getMonth() {
		return recent || inWeek ? null : MONTH_AND_DAY_FORMATTER.format(order.getDueDate());
	}

	/**
	 * Returns the full weekday name for older orders.
	 *
	 * @return the full weekday name or null
	 */
	public String getFullDay() {
		return recent || inWeek ? null : WEEKDAY_FULLNAME_FORMATTER.format(order.getDueDate());
	}

	/**
	 * Returns the current state of the order.
	 *
	 * @return the order state as string
	 */
	public String getState() {
		return order.getState().toString();
	}

	/**
	 * Returns the full name of the customer who placed the order.
	 *
	 * @return the customer's full name
	 */
	public String getFullName() {
		return order.getCustomer().getFullName();
	}

	/**
	 * Returns the list of order items.
	 *
	 * @return list of {@link OrderItem}
	 */
	public List<OrderItem> getItems() {
		return order.getItems();
	}
}
