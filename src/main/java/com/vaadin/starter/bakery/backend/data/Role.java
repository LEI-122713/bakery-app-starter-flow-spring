package com.vaadin.starter.bakery.backend.data;

/**
 * Utility class defining user roles in the system.
 */
public class Role {

	/** Role for baristas */
	public static final String BARISTA = "barista";

	/** Role for bakers */
	public static final String BAKER = "baker";

	/** Administrator role with access to all views */
	public static final String ADMIN = "admin";

	/** Private constructor to prevent instantiation */
	private Role() {
		// Static methods and fields only
	}

	/**
	 * Returns all defined roles.
	 *
	 * @return array of all role names
	 */
	public static String[] getAllRoles() {
		return new String[]{BARISTA, BAKER, ADMIN};
	}
}
