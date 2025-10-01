package com.vaadin.starter.bakery.backend.data.entity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Version;

/**
 * Base class for all entities providing ID and version fields for persistence.
 * <p>
 * Implements {@link Serializable} and overrides {@link #equals(Object)} and {@link #hashCode()}
 * based on ID and version.
 */
@MappedSuperclass
public abstract class AbstractEntity implements Serializable {

	@Id
	@GeneratedValue
	private Long id;

	@Version
	private int version;

	/**
	 * Returns the ID of the entity.
	 *
	 * @return the entity ID
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Returns the version of the entity.
	 *
	 * @return the entity version
	 */
	public int getVersion() {
		return version;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, version);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		AbstractEntity that = (AbstractEntity) o;
		return version == that.version &&
				Objects.equals(id, that.id);
	}
}
