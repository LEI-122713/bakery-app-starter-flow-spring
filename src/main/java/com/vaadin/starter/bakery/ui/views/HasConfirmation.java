package com.vaadin.starter.bakery.ui.views;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;

/**
 * Interface for components that provide a confirmation dialog.
 */
public interface HasConfirmation {

	/**
	 * Sets the confirmation dialog instance.
	 *
	 * @param confirmDialog the ConfirmDialog to set
	 */
	void setConfirmDialog(ConfirmDialog confirmDialog);

	/**
	 * Returns the currently set confirmation dialog.
	 *
	 * @return the ConfirmDialog instance
	 */
	ConfirmDialog getConfirmDialog();
}
