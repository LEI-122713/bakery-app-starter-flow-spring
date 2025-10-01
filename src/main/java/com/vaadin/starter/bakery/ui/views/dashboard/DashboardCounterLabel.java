package com.vaadin.starter.bakery.ui.views.dashboard;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.template.Id;
import com.vaadin.starter.bakery.ui.views.storefront.beans.OrdersCountData;

/**
 * DashboardCounterLabel is a LitTemplate component that displays a counter widget
 * on the dashboard.
 * <p>
 * It contains a title, subtitle, and a numeric count, typically used to show
 * summary statistics such as total orders, pending orders, or similar metrics.
 * <p>
 * The corresponding frontend template is defined in
 * <code>dashboard-counter-label.js</code>.
 */
@Tag("dashboard-counter-label")
@JsModule("./src/views/dashboard/dashboard-counter-label.js")
public class DashboardCounterLabel extends LitTemplate {

	@Id("title")
	private H4 title;

	@Id("subtitle")
	private Div subtitle;

	@Id("count")
	private Span count;

	/**
	 * Sets the data for the counter display.
	 *
	 * @param data an {@link OrdersCountData} object containing the title, subtitle, and count value
	 */
	public void setOrdersCountData(OrdersCountData data) {
		title.setText(data.getTitle());
		subtitle.setText(data.getSubtitle());
		count.setText(String.valueOf(data.getCount()));
	}
}
