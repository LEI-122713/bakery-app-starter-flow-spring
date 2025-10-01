package com.vaadin.starter.bakery.ui.utils;

/**
 * Utility class for generating template-based URLs or navigation paths
 * in the Bakery application.
 */
public class TemplateUtil {

	/**
	 * Generates a location string by combining a base page path with an optional entity ID.
	 * <p>
	 * If the entity ID is {@code null} or empty, the result is just the base page.
	 * Otherwise, the entity ID is appended to the base page separated by a slash.
	 *
	 * @param basePage the base page path
	 * @param entityId the optional entity ID to append
	 * @return the combined location string
	 */
	public static String generateLocation(String basePage, String entityId) {
		return basePage + (entityId == null || entityId.isEmpty() ? "" : "/" + entityId);
	}
}
