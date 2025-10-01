package com.vaadin.starter.bakery.backend.data.entity.util;

import com.vaadin.starter.bakery.backend.data.entity.AbstractEntity;

/**
 * Utility class for operations related to entity classes.
 */
public final class EntityUtil {

	private EntityUtil() {
		// Private constructor to prevent instantiation
	}

	/**
	 * Returns the simple name of the given entity class.
	 * <p>
	 * Assumes main entities have simple one-word names. Metadata could be added to the class if needed.
	 *
	 * @param type the entity class
	 * @return the simple name of the entity class
	 */
	public static final String getName(Class<? extends AbstractEntity> type) {
		return type.getSimpleName();
	}
}
