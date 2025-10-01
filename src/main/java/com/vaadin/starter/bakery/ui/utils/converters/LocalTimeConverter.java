package com.vaadin.starter.bakery.ui.utils.converters;

import static com.vaadin.starter.bakery.ui.dataproviders.DataProviderUtil.convertIfNotNull;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.HOUR_FORMATTER;

import java.time.LocalTime;

/**
 * Converter class for formatting {@link LocalTime} values into strings.
 * <p>
 * This class provides a method to convert a {@link LocalTime} object
 * into a human-readable hour representation suitable for display in the UI.
 */
public class LocalTimeConverter {

	/**
	 * Converts the given {@link LocalTime} value to a formatted string.
	 * <p>
	 * If the input value is {@code null}, this method returns {@code null}.
	 *
	 * @param modelValue the {@link LocalTime} value to format
	 * @return the formatted time string, or {@code null} if the input is {@code null}
	 */
	public String encode(LocalTime modelValue) {
		return convertIfNotNull(modelValue, HOUR_FORMATTER::format);
	}
}
