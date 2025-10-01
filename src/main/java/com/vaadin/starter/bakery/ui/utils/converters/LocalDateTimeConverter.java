package com.vaadin.starter.bakery.ui.utils.converters;

import static com.vaadin.starter.bakery.ui.dataproviders.DataProviderUtil.convertIfNotNull;
import static com.vaadin.starter.bakery.ui.utils.FormattingUtils.FULL_DATE_FORMATTER;

import java.time.LocalDateTime;

/**
 * Converter class for formatting {@link LocalDateTime} values into strings.
 * <p>
 * This class combines a full date formatter with a time formatter to produce
 * a human-readable representation of both date and time for display in the UI.
 */
public class LocalDateTimeConverter {

	private static final LocalTimeConverter TIME_FORMATTER = new LocalTimeConverter();

	/**
	 * Converts the given {@link LocalDateTime} value to a formatted string.
	 * <p>
	 * If the input value is {@code null}, this method returns {@code null}.
	 *
	 * @param modelValue the {@link LocalDateTime} value to format
	 * @return the formatted date-time string, or {@code null} if the input is {@code null}
	 */
	public String encode(LocalDateTime modelValue) {
		return convertIfNotNull(modelValue,
				v -> FULL_DATE_FORMATTER.format(v) + " " + TIME_FORMATTER.encode(v.toLocalTime()));
	}
}
