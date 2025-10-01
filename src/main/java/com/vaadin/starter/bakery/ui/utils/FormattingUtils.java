package com.vaadin.starter.bakery.ui.utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.TemporalField;
import java.time.temporal.WeekFields;

/**
 * Utility class for formatting dates, times, and numeric values in the Bakery UI.
 * <p>
 * Provides preconfigured {@link DateTimeFormatter} instances, currency formatting,
 * and helpers for displaying month names, weekdays, and prices consistently
 * according to the application locale.
 */
public class FormattingUtils {

	/** Default decimal pattern for UI display. */
	public static final String DECIMAL_ZERO = "0.00";

	/** Formatter for month name and day number, e.g., "Nov 20". */
	public static final DateTimeFormatter MONTH_AND_DAY_FORMATTER =
			DateTimeFormatter.ofPattern("MMM d", BakeryConst.APP_LOCALE);

	/** Formatter for full weekday name, e.g., "Monday". */
	public static final DateTimeFormatter WEEKDAY_FULLNAME_FORMATTER =
			DateTimeFormatter.ofPattern("EEEE", BakeryConst.APP_LOCALE);

	/** Temporal field for extracting the week of the year from a date. */
	public static final TemporalField WEEK_OF_YEAR_FIELD =
			WeekFields.of(BakeryConst.APP_LOCALE).weekOfWeekBasedYear();

	/** Formatter for short weekday and day, e.g., "Mon 20". */
	public static final DateTimeFormatter SHORT_DAY_FORMATTER =
			DateTimeFormatter.ofPattern("E d", BakeryConst.APP_LOCALE);

	/** Full date formatter, e.g., "03.03.2001". */
	public static final DateTimeFormatter FULL_DATE_FORMATTER =
			DateTimeFormatter.ofPattern("dd.MM.yyyy", BakeryConst.APP_LOCALE);

	/** Formatter for hours with AM/PM, e.g., "2:00 PM". */
	public static final DateTimeFormatter HOUR_FORMATTER =
			DateTimeFormatter.ofPattern("h:mm a", BakeryConst.APP_LOCALE);

	/**
	 * Returns the full month name of the given date according to the application locale.
	 *
	 * @param date the {@link LocalDate} to extract the month from
	 * @return the full month name, e.g., "November"
	 */
	public static String getFullMonthName(LocalDate date) {
		return date.getMonth().getDisplayName(TextStyle.FULL, BakeryConst.APP_LOCALE);
	}

	/**
	 * Formats an integer value in cents as a currency string according to the application locale.
	 *
	 * @param valueInCents the value in cents
	 * @return the formatted currency string, e.g., "$12.34"
	 */
	public static String formatAsCurrency(int valueInCents) {
		return NumberFormat.getCurrencyInstance(BakeryConst.APP_LOCALE)
				.format(BigDecimal.valueOf(valueInCents, 2));
	}

	/**
	 * Returns a {@link DecimalFormat} instance for formatting UI prices without grouping separators.
	 *
	 * @return a configured {@link DecimalFormat} for price display
	 */
	public static DecimalFormat getUiPriceFormatter() {
		DecimalFormat formatter = new DecimalFormat("#" + DECIMAL_ZERO,
				DecimalFormatSymbols.getInstance(BakeryConst.APP_LOCALE));
		formatter.setGroupingUsed(false);
		return formatter;
	}
}
