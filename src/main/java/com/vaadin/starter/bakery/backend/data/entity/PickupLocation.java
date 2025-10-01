package com.vaadin.starter.bakery.backend.data.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * Entity representing a pickup location for orders.
 */
@Entity
public class PickupLocation extends AbstractEntity {

	@Size(max = 255)
	@NotBlank
	@Column(unique = true)
	private String name;

	/**
	 * Returns the name of the pickup location.
	 *
	 * @return the location name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the pickup location.
	 *
	 * @param name the location name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
}
