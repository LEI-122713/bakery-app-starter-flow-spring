package com.vaadin.starter.bakery.backend.data;

/**
 * Represents various delivery statistics for dashboard reporting.
 */
public class DeliveryStats {

	private int deliveredToday;
	private int dueToday;
	private int dueTomorrow;
	private int notAvailableToday;
	private int newOrders;

	/**
	 * Returns the number of orders delivered today.
	 *
	 * @return delivered today count
	 */
	public int getDeliveredToday() {
		return deliveredToday;
	}

	/**
	 * Sets the number of orders delivered today.
	 *
	 * @param deliveredToday delivered today count
	 */
	public void setDeliveredToday(int deliveredToday) {
		this.deliveredToday = deliveredToday;
	}

	/**
	 * Returns the number of orders due today.
	 *
	 * @return due today count
	 */
	public int getDueToday() {
		return dueToday;
	}

	/**
	 * Sets the number of orders due today.
	 *
	 * @param dueToday due today count
	 */
	public void setDueToday(int dueToday) {
		this.dueToday = dueToday;
	}

	/**
	 * Returns the number of orders due tomorrow.
	 *
	 * @return due tomorrow count
	 */
	public int getDueTomorrow() {
		return dueTomorrow;
	}

	/**
	 * Sets the number of orders due tomorrow.
	 *
	 * @param dueTomorrow due tomorrow count
	 */
	public void setDueTomorrow(int dueTomorrow) {
		this.dueTomorrow = dueTomorrow;
	}

	/**
	 * Returns the number of orders not available today.
	 *
	 * @return not available today count
	 */
	public int getNotAvailableToday() {
		return notAvailableToday;
	}

	/**
	 * Sets the number of orders not available today.
	 *
	 * @param notAvailableToday not available today count
	 */
	public void setNotAvailableToday(int notAvailableToday) {
		this.notAvailableToday = notAvailableToday;
	}

	/**
	 * Returns the number of new orders.
	 *
	 * @return new orders count
	 */
	public int getNewOrders() {
		return newOrders;
	}

	/**
	 * Sets the number of new orders.
	 *
	 * @param newOrders new orders count
	 */
	public void setNewOrders(int newOrders) {
		this.newOrders = newOrders;
	}
}
