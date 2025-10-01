package com.vaadin.starter.bakery.ui.views.storefront.converters;

import java.io.Serializable;

/**
 * Represents a date in the storefront context with day, weekday, and full date strings.
 */
public class StorefrontDate implements Serializable {

	private String day;
	private String weekday;
	private String date;

	/**
	 * Returns the full date string.
	 *
	 * @return the date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * Sets the full date string.
	 *
	 * @param date the date to set
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * Returns the day portion of the date.
	 *
	 * @return the day
	 */
	public String getDay() {
		return day;
	}

	/**
	 * Sets the day portion of the date.
	 *
	 * @param day the day to set
	 */
	public void setDay(String day) {
		this.day = day;
	}

	/**
	 * Returns the weekday name of the date.
	 *
	 * @return the weekday
	 */
	public String getWeekday() {
		return weekday;
	}

	/**
	 * Sets the weekday name of the date.
	 *
	 * @param weekday the weekday to set
	 */
	public void setWeekday(String weekday) {
		this.weekday = weekday;
	}
}
