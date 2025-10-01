package com.vaadin.starter.bakery.ui.utils.converters;

import com.vaadin.starter.bakery.ui.dataproviders.DataProviderUtil;
import com.vaadin.starter.bakery.ui.utils.FormattingUtils;

/**
 * Utility class for formatting integer values as currency strings.
 * <p>
 * This class provides a method to convert an {@link Integer} into a
 * localized currency representation suitable for display in the UI.
 */
public class CurrencyFormatter {

	/**
	 * Converts the given integer value to a currency-formatted string.
	 * <p>
	 * If the input value is {@code null}, this method returns {@code null}.
	 *
	 * @param modelValue the integer value to format
	 * @return the formatted currency string, or {@code null} if the input is {@code null}
	 */
	public String encode(Integer modelValue) {
		return DataProviderUtil.convertIfNotNull(modelValue, FormattingUtils::formatAsCurrency);
	}
}
