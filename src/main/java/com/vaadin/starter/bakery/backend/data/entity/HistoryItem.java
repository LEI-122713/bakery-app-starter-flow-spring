package com.vaadin.starter.bakery.backend.data.entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.vaadin.starter.bakery.backend.data.OrderState;

/**
 * Entity representing a historical record of an action or state change related to an order.
 */
@Entity
public class HistoryItem extends AbstractEntity {

	private OrderState newState;

	@NotBlank
	@Size(max = 255)
	private String message;

	@NotNull
	private LocalDateTime timestamp;

	@ManyToOne
	@NotNull
	private User createdBy;

	/**
	 * Default constructor required by JPA.
	 */
	HistoryItem() {
		// Empty constructor is needed by Spring Data / JPA
	}

	/**
	 * Constructs a new HistoryItem with the creator and message.
	 * Timestamp is automatically set to current time.
	 *
	 * @param createdBy the user who created the history item
	 * @param message   the message describing the history item
	 */
	public HistoryItem(User createdBy, String message) {
		this.createdBy = createdBy;
		this.message = message;
		this.timestamp = LocalDateTime.now();
	}

	/**
	 * Returns the new state associated with this history item.
	 *
	 * @return the order state
	 */
	public OrderState getNewState() {
		return newState;
	}

	/**
	 * Sets the new state associated with this history item.
	 *
	 * @param newState the order state to set
	 */
	public void setNewState(OrderState newState) {
		this.newState = newState;
	}

	/**
	 * Returns the message describing this history item.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Sets the message describing this history item.
	 *
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * Returns the timestamp when this history item was created.
	 *
	 * @return the timestamp
	 */
	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	/**
	 * Sets the timestamp for this history item.
	 *
	 * @param timestamp the timestamp to set
	 */
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * Returns the user who created this history item.
	 *
	 * @return the creator
	 */
	public User getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets the user who created this history item.
	 *
	 * @param createdBy the creator to set
	 */
	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}
}
