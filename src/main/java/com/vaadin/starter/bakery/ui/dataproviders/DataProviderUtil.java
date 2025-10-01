/**
 * Utility class providing helper methods for converting values and creating
 * label generators for Vaadin data providers.
 */
package com.vaadin.starter.bakery.ui.dataproviders;

import java.util.function.Function;
import java.util.function.Supplier;

import com.vaadin.flow.component.ItemLabelGenerator;

public class DataProviderUtil {

	/**
	 * Converts the given source value using the provided converter function, if the source is not null.
	 * <p>
	 * If the source is null, this method returns {@code null}.
	 *
	 * @param <S> the type of the source value
	 * @param <T> the type of the target value
	 * @param source the source value, may be null
	 * @param converter the conversion function to apply if the source is not null
	 * @return the converted value, or {@code null} if the source is null
	 */
	public static <S, T> T convertIfNotNull(S source, Function<S, T> converter) {
		return convertIfNotNull(source, converter, () -> null);
	}

	/**
	 * Converts the given source value using the provided converter function, if the source is not null.
	 * <p>
	 * If the source is null, the value provided by the {@code nullValueSupplier} is returned instead.
	 *
	 * @param <S> the type of the source value
	 * @param <T> the type of the target value
	 * @param source the source value, may be null
	 * @param converter the conversion function to apply if the source is not null
	 * @param nullValueSupplier supplier for the value to return if the source is null
	 * @return the converted value, or a value from {@code nullValueSupplier} if the source is null
	 */
	public static <S, T> T convertIfNotNull(S source, Function<S, T> converter, Supplier<T> nullValueSupplier) {
		return source != null ? converter.apply(source) : nullValueSupplier.get();
	}

	/**
	 * Creates an {@link ItemLabelGenerator} that uses the provided converter function
	 * to generate string labels for items.
	 * <p>
	 * If the item is {@code null}, an empty string is returned.
	 *
	 * @param <T> the type of the items
	 * @param converter the function that converts items into their string representation
	 * @return an item label generator that applies the converter function
	 */
	public static <T> ItemLabelGenerator<T> createItemLabelGenerator(Function<T, String> converter) {
		return item -> convertIfNotNull(item, converter, () -> "");
	}
}
