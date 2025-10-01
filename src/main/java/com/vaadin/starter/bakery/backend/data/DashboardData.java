package com.vaadin.starter.bakery.backend.data;

import java.util.LinkedHashMap;
import java.util.List;

import com.vaadin.starter.bakery.backend.data.entity.Product;

/**
 * Data transfer object for dashboard statistics including delivery stats, monthly and yearly deliveries,
 * sales per month, and product-specific delivery counts.
 */
public class DashboardData {

	private DeliveryStats deliveryStats;
	private List<Number> deliveriesThisMonth;
	private List<Number> deliveriesThisYear;
	private Number[][] salesPerMonth;
	private LinkedHashMap<Product, Integer> productDeliveries;

	/**
	 * Returns delivery statistics.
	 *
	 * @return the delivery stats
	 */
	public DeliveryStats getDeliveryStats() {
		return deliveryStats;
	}

	/**
	 * Sets the delivery statistics.
	 *
	 * @param deliveryStats the delivery stats to set
	 */
	public void setDeliveryStats(DeliveryStats deliveryStats) {
		this.deliveryStats = deliveryStats;
	}

	/**
	 * Returns the list of deliveries for each day of the current month.
	 *
	 * @return deliveries this month
	 */
	public List<Number> getDeliveriesThisMonth() {
		return deliveriesThisMonth;
	}

	/**
	 * Sets the list of deliveries for each day of the current month.
	 *
	 * @param deliveriesThisMonth deliveries this month
	 */
	public void setDeliveriesThisMonth(List<Number> deliveriesThisMonth) {
		this.deliveriesThisMonth = deliveriesThisMonth;
	}

	/**
	 * Returns the list of deliveries for each month of the current year.
	 *
	 * @return deliveries this year
	 */
	public List<Number> getDeliveriesThisYear() {
		return deliveriesThisYear;
	}

	/**
	 * Sets the list of deliveries for each month of the current year.
	 *
	 * @param deliveriesThisYear deliveries this year
	 */
	public void setDeliveriesThisYear(List<Number> deliveriesThisYear) {
		this.deliveriesThisYear = deliveriesThisYear;
	}

	/**
	 * Returns the sales per month array for a specific month index.
	 *
	 * @param i the month index
	 * @return sales for the month
	 */
	public Number[] getSalesPerMonth(int i) {
		return salesPerMonth[i];
	}

	/**
	 * Sets the sales per month array.
	 *
	 * @param salesPerMonth 2D array representing sales per month
	 */
	public void setSalesPerMonth(Number[][] salesPerMonth) {
		this.salesPerMonth = salesPerMonth;
	}

	/**
	 * Returns the map of products to their delivery counts.
	 *
	 * @return product deliveries
	 */
	public LinkedHashMap<Product, Integer> getProductDeliveries() {
		return productDeliveries;
	}

	/**
	 * Sets the map of products to their delivery counts.
	 *
	 * @param productDeliveries product deliveries map
	 */
	public void setProductDeliveries(LinkedHashMap<Product, Integer> productDeliveries) {
		this.productDeliveries = productDeliveries;
	}
}
