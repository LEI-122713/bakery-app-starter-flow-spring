package com.vaadin.starter.bakery.ui.components;

import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.DebounceSettings;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.Synchronize;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.dom.DebouncePhase;

/**
 * A reusable search bar component built using Vaadin's LitTemplate.
 * <p>
 * This component combines a text field for input, a clear button to reset the field,
 * an action button (e.g., for submitting the search), and an optional checkbox
 * (typically used to toggle additional filter options). It is backed by a
 * client-side web component defined in {@code ./src/components/search-bar.js}.
 * </p>
 * <p>
 * The component emits {@link FilterChanged} events whenever:
 * <ul>
 *   <li>The user types into the search field (debounced with a 300ms trailing delay)</li>
 *   <li>The clear button is clicked (which clears the field)</li>
 *   <li>The checkbox state changes</li>
 * </ul>
 * </p>
 *
 * @author Vaadin Ltd
 * @since 1.0
 */
@Tag("search-bar")
@JsModule("./src/components/search-bar.js")
public class SearchBar extends LitTemplate {

	@Id("field")
	private TextField textField;

	@Id("clear")
	private Button clearButton;

	@Id("action")
	private Button actionButton;

	/**
	 * Constructs a new {@code SearchBar} instance.
	 * <p>
	 * Configures the internal text field to use {@link ValueChangeMode#EAGER} so that
	 * value changes are sent to the server immediately (subject to debouncing).
	 * Registers event listeners to:
	 * <ul>
	 *   <li>Fire a {@link FilterChanged} event when the search text changes (debounced)</li>
	 *   <li>Clear the text field and uncheck the checkbox when the clear button is clicked</li>
	 *   <li>Fire a {@link FilterChanged} event when the checkbox state changes</li>
	 * </ul>
	 * </p>
	 */
	public SearchBar() {
		textField.setValueChangeMode(ValueChangeMode.EAGER);

		ComponentUtil.addListener(textField, SearchValueChanged.class,
				e -> fireEvent(new FilterChanged(this, false)));

		clearButton.addClickListener(e -> {
			textField.clear();
			getElement().setProperty("checkboxChecked", false);
		});

		getElement().addPropertyChangeListener("checkboxChecked", e -> fireEvent(new FilterChanged(this, false)));
	}

	/**
	 * Returns the current filter text entered by the user.
	 *
	 * @return the current value of the search text field, or an empty string if empty
	 */
	public String getFilter() {
		return textField.getValue();
	}

	/**
	 * Returns whether the checkbox in the search bar is currently checked.
	 * <p>
	 * This method is synchronized with the client-side property {@code checkboxChecked}
	 * so that changes on the client are reflected on the server.
	 * </p>
	 *
	 * @return {@code true} if the checkbox is checked, {@code false} otherwise
	 */
	@Synchronize("checkbox-checked-changed")
	public boolean isCheckboxChecked() {
		return getElement().getProperty("checkboxChecked", false);
	}

	/**
	 * Sets the placeholder text displayed in the search text field when it is empty.
	 *
	 * @param placeHolder the placeholder text to display; may be {@code null}
	 */
	public void setPlaceHolder(String placeHolder) {
		textField.setPlaceholder(placeHolder);
	}

	/**
	 * Sets the label text for the action button (e.g., "Search", "Apply", etc.).
	 * <p>
	 * This updates the client-side property {@code buttonText}, which is bound
	 * to the button's label in the web component template.
	 * </p>
	 *
	 * @param actionText the text to display on the action button; may be {@code null}
	 */
	public void setActionText(String actionText) {
		getElement().setProperty("buttonText", actionText);
	}

	/**
	 * Sets the label text for the optional checkbox (e.g., "Include archived", etc.).
	 * <p>
	 * This updates the client-side property {@code checkboxText}, which is bound
	 * to the checkbox's label in the web component template.
	 * </p>
	 *
	 * @param checkboxText the text to display next to the checkbox; may be {@code null}
	 */
	public void setCheckboxText(String checkboxText) {
		getElement().setProperty("checkboxText", checkboxText);
	}

	/**
	 * Adds a listener that is notified whenever the filter criteria change.
	 * <p>
	 * This includes changes to the search text (debounced) and the checkbox state.
	 * </p>
	 *
	 * @param listener the listener to add; must not be {@code null}
	 */
	public void addFilterChangeListener(ComponentEventListener<FilterChanged> listener) {
		this.addListener(FilterChanged.class, listener);
	}

	/**
	 * Adds a click listener to the action button.
	 * <p>
	 * Typically used to trigger a search or apply filters immediately.
	 * </p>
	 *
	 * @param listener the click listener to add; must not be {@code null}
	 */
	public void addActionClickListener(ComponentEventListener<ClickEvent<Button>> listener) {
		actionButton.addClickListener(listener);
	}

	/**
	 * Returns the underlying action {@link Button} component.
	 * <p>
	 * This allows direct access for advanced customization (e.g., styling, disabling).
	 * Use with caution, as it bypasses the encapsulation provided by this component.
	 * </p>
	 *
	 * @return the action button instance
	 */
	public Button getActionButton() {
		return actionButton;
	}

	/**
	 * DOM event fired when the value of the search text field changes.
	 * <p>
	 * This event is debounced with a 300ms trailing delay to avoid excessive server calls
	 * during rapid typing.
	 * </p>
	 */
	@DomEvent(value = "value-changed", debounce = @DebounceSettings(timeout = 300, phases = DebouncePhase.TRAILING))
	public static class SearchValueChanged extends ComponentEvent<TextField> {
		/**
		 * Creates a new {@code SearchValueChanged} event.
		 *
		 * @param source     the TextField that fired the event
		 * @param fromClient {@code true} if the event originated from the client, {@code false} otherwise
		 */
		public SearchValueChanged(TextField source, boolean fromClient) {
			super(source, fromClient);
		}
	}

	/**
	 * Event fired by the {@link SearchBar} when the filter criteria change.
	 * <p>
	 * This includes changes to the search text (via {@link SearchValueChanged})
	 * and changes to the checkbox state.
	 * </p>
	 */
	public static class FilterChanged extends ComponentEvent<SearchBar> {
		/**
		 * Creates a new {@code FilterChanged} event.
		 *
		 * @param source     the SearchBar that fired the event
		 * @param fromClient {@code true} if the event originated from the client, {@code false} otherwise
		 */
		public FilterChanged(SearchBar source, boolean fromClient) {
			super(source, fromClient);
		}
	}
}