package com.vaadin.starter.bakery.ui.entities;

/**
 * Represents information about a navigable page in the application.
 * <p>
 * Each {@code PageInfo} instance contains a navigation link, an icon identifier,
 * and a title. This can be used for building menus, navigation bars, or
 * other UI components that require page metadata.
 */
public class PageInfo {
	private final String link;
	private final String icon;
	private final String title;

	/**
	 * Constructs a new {@link PageInfo} with the specified link, icon, and title.
	 *
	 * @param link  the navigation link (e.g., a route path)
	 * @param icon  the icon identifier representing the page
	 * @param title the display title of the page
	 */
	public PageInfo(String link, String icon, String title) {
		this.link = link;
		this.icon = icon;
		this.title = title;
	}

	/**
	 * Returns the navigation link of the page.
	 *
	 * @return the link as a {@link String}
	 */
	public String getLink() {
		return link;
	}

	/**
	 * Returns the icon identifier of the page.
	 *
	 * @return the icon as a {@link String}
	 */
	public String getIcon() {
		return icon;
	}

	/**
	 * Returns the display title of the page.
	 *
	 * @return the title as a {@link String}
	 */
	public String getTitle() {
		return title;
	}
}
