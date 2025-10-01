package com.vaadin.starter.bakery.ui.views.storefront.beans;

/**
 * Represents the data for the count of orders, including a title, subtitle, and numeric count.
 */
public class OrdersCountData {

	private String title;
	private String subtitle;
	private Integer count;

	/**
	 * Default constructor for OrdersCountData.
	 */
	public OrdersCountData() {
	}

	/**
	 * Constructs an OrdersCountData with specified title, subtitle, and count.
	 *
	 * @param title    the title of the orders count
	 * @param subtitle the subtitle of the orders count
	 * @param count    the numeric count of orders
	 */
	public OrdersCountData(String title, String subtitle, Integer count) {
		this.title = title;
		this.subtitle = subtitle;
		this.count = count;
	}

	/**
	 * Returns the title of the orders count.
	 *
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Sets the title of the orders count.
	 *
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Returns the subtitle of the orders count.
	 *
	 * @return the subtitle
	 */
	public String getSubtitle() {
		return subtitle;
	}

	/**
	 * Sets the subtitle of the orders count.
	 *
	 * @param subtitle the subtitle to set
	 */
	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
	}

	/**
	 * Returns the numeric count of orders.
	 *
	 * @return the count
	 */
	public Integer getCount() {
		return count;
	}

	/**
	 * Sets the numeric count of orders.
	 *
	 * @param count the count to set
	 */
	public void setCount(Integer count) {
		this.count = count;
	}
}
