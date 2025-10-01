package com.vaadin.starter.bakery.ui.views.orderedit;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.shared.Registration;
import com.vaadin.starter.bakery.backend.data.entity.HistoryItem;
import com.vaadin.starter.bakery.backend.data.entity.Order;
import com.vaadin.starter.bakery.backend.data.entity.Product;
import com.vaadin.starter.bakery.ui.events.CancelEvent;
import com.vaadin.starter.bakery.ui.events.SaveEvent;
import com.vaadin.starter.bakery.ui.utils.converters.CurrencyFormatter;
import com.vaadin.starter.bakery.ui.utils.converters.LocalDateTimeConverter;
import com.vaadin.starter.bakery.ui.utils.converters.LocalTimeConverter;
import com.vaadin.starter.bakery.ui.views.storefront.converters.StorefrontLocalDateConverter;
import com.vaadin.starter.bakery.ui.views.storefront.events.CommentEvent;
import com.vaadin.starter.bakery.ui.views.storefront.events.EditEvent;

import elemental.json.Json;
import elemental.json.JsonArray;
import elemental.json.JsonObject;

/**
 * Component for displaying a full, read-only summary of an order and
 * providing functionality to add comments, edit, save, cancel, or navigate back.
 * <p>
 * Handles the conversion of order data to JSON for the frontend template and formats
 * dates, times, and currency values for display.
 */
@Tag("order-details")
@JsModule("./src/views/orderedit/order-details.js")
public class OrderDetails extends LitTemplate {

	private Order order;

	@Id("back")
	private Button back;

	@Id("cancel")
	private Button cancel;

	@Id("save")
	private Button save;

	@Id("edit")
	private Button edit;

	@Id("history")
	private Element history;

	@Id("comment")
	private Element comment;

	@Id("sendComment")
	private Button sendComment;

	@Id("commentField")
	private TextField commentField;

	private boolean isDirty;

	/**
	 * Constructs the OrderDetails component and sets up event listeners
	 * for save, cancel, edit, and send comment actions.
	 */
	public OrderDetails() {
		sendComment.addClickListener(e -> {
			String message = commentField.getValue();
			message = message == null ? "" : message.trim();
			if (!message.isEmpty()) {
				commentField.clear();
				fireEvent(new CommentEvent(this, order.getId(), message));
			}
		});
		save.addClickListener(e -> fireEvent(new SaveEvent(this, false)));
		cancel.addClickListener(e -> fireEvent(new CancelEvent(this, false)));
		edit.addClickListener(e -> fireEvent(new EditEvent(this)));
	}

	/**
	 * Displays the given order in the template and optionally marks it as in review mode.
	 *
	 * @param order  the order to display
	 * @param review if true, enables review mode and marks the component as dirty
	 */
	public void display(Order order, boolean review) {
		getElement().setProperty("review", review);
		this.order = order;

		JsonObject item = beanToJson(order);

		// Include formatted values
		item.put("formattedDueDate", beanToJson(new StorefrontLocalDateConverter().encode(order.getDueDate())));
		item.put("formattedDueTime", new LocalTimeConverter().encode(order.getDueTime()));
		item.put("formattedTotalPrice", new CurrencyFormatter().encode(order.getTotalPrice()));

		JsonArray orderItems = item.getArray("items");
		for (int i = 0; i < orderItems.length(); i++) {
			JsonObject itemProduct = orderItems.getObject(i).getObject("product");
			Product product = order.getItems().get(i).getProduct();
			itemProduct.put("formattedPrice", new CurrencyFormatter().encode(product.getPrice()));
		}

		JsonArray orderHistory = item.getArray("history");
		for (int i = 0; i < orderHistory.length(); i++) {
			JsonObject itemHistory = orderHistory.getObject(i);
			HistoryItem historyItem = order.getHistory().get(i);
			itemHistory.put("formattedTimestamp", new LocalDateTimeConverter().encode(historyItem.getTimestamp()));
		}

		getElement().setPropertyJson("item", item);

		if (!review) {
			commentField.clear();
		}
		this.isDirty = review;
	}

	/**
	 * Converts a Java bean to a JSON object using Jackson.
	 *
	 * @param bean the object to convert
	 * @return the resulting JSON object, or null if conversion fails
	 */
	private JsonObject beanToJson(Object bean) {
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.registerModule(new JavaTimeModule());
			return Json.parse(objectMapper.writeValueAsString(bean));
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Returns whether the component is in a dirty state (review mode).
	 *
	 * @return true if dirty, false otherwise
	 */
	public boolean isDirty() {
		return isDirty;
	}

	/**
	 * Sets the dirty state of the component.
	 *
	 * @param isDirty true to mark as dirty, false otherwise
	 */
	public void setDirty(boolean isDirty) {
		this.isDirty = isDirty;
	}

	public Registration addSaveListenter(ComponentEventListener<SaveEvent> listener) {
		return addListener(SaveEvent.class, listener);
	}

	public Registration addEditListener(ComponentEventListener<EditEvent> listener) {
		return addListener(EditEvent.class, listener);
	}

	public Registration addBackListener(ComponentEventListener<ClickEvent<Button>> listener) {
		return back.addClickListener(listener);
	}

	public Registration addCommentListener(ComponentEventListener<CommentEvent> listener) {
		return addListener(CommentEvent.class, listener);
	}

	public Registration addCancelListener(ComponentEventListener<CancelEvent> listener) {
		return addListener(CancelEvent.class, listener);
	}
}
