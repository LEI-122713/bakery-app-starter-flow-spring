package com.vaadin.starter.bakery.backend.data.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Objects;

/**
 * Entity representing a product available for orders.
 * <p>
 * The price is stored as an integer representing the real price multiplied by 100 to avoid rounding errors.
 */
@Entity
public class Product extends AbstractEntity {

	@NotBlank(message = "{bakery.name.required}")
	@Size(max = 255)
	@Column(unique = true)
	private String name;

	@Min(value = 0, message = "{bakery.price.limits}")
	@Max(value = 100000, message = "{bakery.price.limits}")
	private Integer price;

	/**
	 * Returns the name of the product.
	 *
	 * @return the product name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name of the product.
	 *
	 * @param name the product name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns the price of the product (stored as integer * 100).
	 *
	 * @return the product price
	 */
	public Integer getPrice() {
		return price;
	}

	/**
	 * Sets the price of the product.
	 *
	 * @param price the product price to set
	 */
	public void setPrice(Integer price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return name;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;
		Product that = (Product) o;
		return Objects.equals(name, that.name) &&
				Objects.equals(price, that.price);
	}

	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), name, price);
	}
}
