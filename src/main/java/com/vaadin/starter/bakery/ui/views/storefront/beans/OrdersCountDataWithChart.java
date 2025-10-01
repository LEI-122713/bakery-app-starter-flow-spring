package com.vaadin.starter.bakery.ui.views.storefront.beans;

/**
 * Extends OrdersCountData to include an overall count for chart representation.
 */
public class OrdersCountDataWithChart extends OrdersCountData {

	private Integer overall;

	/**
	 * Default constructor for OrdersCountDataWithChart.
	 */
	public OrdersCountDataWithChart() {
	}

	/**
	 * Constructs an OrdersCountDataWithChart with specified title, subtitle, count, and overall.
	 *
	 * @param title    the title of the orders count
	 * @param subtitle the subtitle of the orders count
	 * @param count    the numeric count of orders
	 * @param overall  the overall count for chart representation
	 */
	public OrdersCountDataWithChart(String title, String subtitle, Integer count, Integer overall) {
		super(title, subtitle, count);
		this.overall = overall;
	}

	/**
	 * Returns the overall count for chart representation.
	 *
	 * @return the overall count
	 */
	public Integer getOverall() {
		return overall;
	}

	/**
	 * Sets the overall count for chart representation.
	 *
	 * @param overall the overall count to set
	 */
	public void setOverall(Integer overall) {
		this.overall = overall;
	}
}
