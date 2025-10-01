package com.vaadin.starter.bakery.ui.views.storefront.converters;

import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.MONTH_AND_DAY_FORMATTER;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.WEEKDAY_FULLNAME_FORMATTER;

import java.time.LocalDate;

/**
 * Converts a {@link LocalDate} into a {@link StorefrontDate} formatted for the storefront display.
 */
public class StorefrontLocalDateConverter {

	/**
	 * Encodes a {@link LocalDate} into a {@link StorefrontDate} containing day, weekday, and full date strings.
	 *
	 * @param modelValue the LocalDate to encode
	 * @return a StorefrontDate representing the given LocalDate, or null if the input is null
	 */
	public StorefrontDate encode(LocalDate modelValue) {
		StorefrontDate result = null;
		if (modelValue != null) {
			result = new StorefrontDate();
			result.setDay(MONTH_AND_DAY_FORMATTER.format(modelValue));
			result.setWeekday(WEEKDAY_FULLNAME_FORMATTER.format(modelValue));
			result.setDate(modelValue.toString());
		}
		return result;
	}
}
