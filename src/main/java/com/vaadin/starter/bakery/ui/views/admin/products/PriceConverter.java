package com.vaadin.starter.bakery.ui.views.admin.products;

import static com.vaadin.starter.bakery.ui.dataproviders.DataProviderUtil.convertIfNotNull;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;

import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;
import com.vaadin.starter.bakery.ui.utils.FormattingUtils;

/**
 * Converter for binding price values between the UI and the model.
 * <p>
 * Converts a {@link String} input from the UI into an {@link Integer} representing
 * the value in cents for the backend model, and vice versa.
 * It uses {@link FormattingUtils#getUiPriceFormatter()} to format and parse values.
 */
class PriceConverter implements Converter<String, Integer> {

	private final DecimalFormat df = FormattingUtils.getUiPriceFormatter();

	/**
	 * Converts a {@link String} from the UI into an {@link Integer} in cents.
	 *
	 * @param presentationValue the value from the UI as a string
	 * @param valueContext the context of the conversion
	 * @return a {@link Result} containing the converted integer or an error if parsing fails
	 */
	@Override
	public Result<Integer> convertToModel(String presentationValue, ValueContext valueContext) {
		try {
			return Result.ok((int) Math.round(df.parse(presentationValue).doubleValue() * 100));
		} catch (ParseException e) {
			return Result.error("Invalid value");
		}
	}

	/**
	 * Converts an {@link Integer} in cents from the model into a formatted {@link String} for the UI.
	 *
	 * @param modelValue the value from the model in cents
	 * @param valueContext the context of the conversion
	 * @return the formatted price string for display in the UI, or an empty string if the model value is null
	 */
	@Override
	public String convertToPresentation(Integer modelValue, ValueContext valueContext) {
		return convertIfNotNull(modelValue, i -> df.format(BigDecimal.valueOf(i, 2)), () -> "");
	}
}
