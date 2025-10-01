package com.vaadin.starter.bakery.ui.utils;

import java.util.Locale;

import org.springframework.data.domain.Sort;

/**
 * Application-wide constants for the Bakery Starter project.
 * <p>
 * This class contains values such as locale, route paths, page titles,
 * default sorting configuration, viewport settings, and notification durations.
 * Many of these constants are used across the UI layer for consistent behavior
 * and display.
 */
public class BakeryConst {

	/** Default application locale. */
	public static final Locale APP_LOCALE = Locale.US;

	/** Route parameter name for order ID. */
	public static final String ORDER_ID = "orderID";

	/** URL segment for editing. */
	public static final String EDIT_SEGMENT = "edit";

	/** Root page route. */
	public static final String PAGE_ROOT = "";

	/** Storefront page route. */
	public static final String PAGE_STOREFRONT = "storefront";

	/** Storefront order page template with optional order ID parameter. */
	public static final String PAGE_STOREFRONT_ORDER_TEMPLATE =
			PAGE_STOREFRONT + "/:" + ORDER_ID + "?";

	/** Storefront order edit page template with order ID and edit segment. */
	public static final String PAGE_STOREFRONT_ORDER_EDIT_TEMPLATE =
			PAGE_STOREFRONT + "/:" + ORDER_ID + "/" + EDIT_SEGMENT;

	/** Storefront order edit route format string. */
	public static final String PAGE_STOREFRONT_ORDER_EDIT =
			"storefront/%d/edit";

	/** Dashboard page route. */
	public static final String PAGE_DASHBOARD = "dashboard";

	/** Users page route. */
	public static final String PAGE_USERS = "users";

	/** Products page route. */
	public static final String PAGE_PRODUCTS = "products";

	/** Page title for storefront. */
	public static final String TITLE_STOREFRONT = "Storefront";

	/** Page title for dashboard. */
	public static final String TITLE_DASHBOARD = "Dashboard";

	/** Page title for users page. */
	public static final String TITLE_USERS = "Users";

	/** Page title for products page. */
	public static final String TITLE_PRODUCTS = "Products";

	/** Page title for logout action. */
	public static final String TITLE_LOGOUT = "Logout";

	/** Page title displayed when a route is not found. */
	public static final String TITLE_NOT_FOUND = "Page was not found";

	/** Default fields used for sorting orders. */
	public static final String[] ORDER_SORT_FIELDS = {"dueDate", "dueTime", "id"};

	/** Default sort direction for orders. */
	public static final Sort.Direction DEFAULT_SORT_DIRECTION = Sort.Direction.ASC;

	/** Default viewport meta tag content for responsive UI. */
	public static final String VIEWPORT =
			"width=device-width, minimum-scale=1, initial-scale=1, user-scalable=yes, viewport-fit=cover";

	/** Default duration for notifications in milliseconds. Mutable for testing. */
	public static int NOTIFICATION_DURATION = 4000;
}
