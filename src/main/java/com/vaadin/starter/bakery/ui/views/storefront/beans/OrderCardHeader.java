package com.vaadin.starter.bakery.ui.views.storefront.beans;

/**
 * Represents the header of an order card with a main and secondary text.
 */
public class OrderCardHeader {

	private String main;
	private String secondary;

	/**
	 * Constructs an OrderCardHeader with specified main and secondary texts.
	 *
	 * @param main      the main text of the order card header
	 * @param secondary the secondary text of the order card header
	 */
	public OrderCardHeader(String main, String secondary) {
		this.main = main;
		this.secondary = secondary;
	}

	/**
	 * Returns the main text of the order card header.
	 *
	 * @return the main text
	 */
	public String getMain() {
		return main;
	}

	/**
	 * Sets the main text of the order card header.
	 *
	 * @param main the main text to set
	 */
	public void setMain(String main) {
		this.main = main;
	}

	/**
	 * Returns the secondary text of the order card header.
	 *
	 * @return the secondary text
	 */
	public String getSecondary() {
		return secondary;
	}

	/**
	 * Sets the secondary text of the order card header.
	 *
	 * @param secondary the secondary text to set
	 */
	public void setSecondary(String secondary) {
		this.secondary = secondary;
	}
}
