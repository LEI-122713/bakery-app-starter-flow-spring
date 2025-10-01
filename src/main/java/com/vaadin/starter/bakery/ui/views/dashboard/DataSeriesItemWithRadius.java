package com.vaadin.starter.bakery.ui.views.dashboard;

import com.vaadin.flow.component.charts.model.DataSeriesItem;

/**
 * Extension of {@link DataSeriesItem} that supports custom radius settings
 * for use in solid gauge or pie charts.
 * <p>
 * Allows specifying both the outer {@code radius} and inner {@code innerRadius}
 * for visual customization of chart segments.
 */
public class DataSeriesItemWithRadius extends DataSeriesItem {

	private String radius;
	private String innerRadius;

	/**
	 * Returns the outer radius of this chart segment.
	 *
	 * @return the outer radius as a string (e.g., "110%")
	 */
	public String getRadius() {
		return radius;
	}

	/**
	 * Sets the outer radius of this chart segment.
	 * Automatically updates the series item to apply the change.
	 *
	 * @param radius the outer radius as a string (e.g., "110%")
	 */
	public void setRadius(String radius) {
		this.radius = radius;
		makeCustomized();
	}

	/**
	 * Returns the inner radius of this chart segment.
	 *
	 * @return the inner radius as a string (e.g., "100%")
	 */
	public String getInnerRadius() {
		return innerRadius;
	}

	/**
	 * Sets the inner radius of this chart segment.
	 * Automatically updates the series item to apply the change.
	 *
	 * @param innerRadius the inner radius as a string (e.g., "100%")
	 */
	public void setInnerRadius(String innerRadius) {
		this.innerRadius = innerRadius;
		makeCustomized();
	}
}
