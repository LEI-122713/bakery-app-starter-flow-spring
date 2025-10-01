package com.vaadin.starter.bakery.ui.views.login;

import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.starter.bakery.app.security.SecurityUtils;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;

/**
 * Login view for the Bakery application.
 * <p>
 * Displays a login overlay allowing users to sign in using their credentials.
 * Redirects logged-in users directly to the {@link StorefrontView}.
 * Supports showing error messages after failed login attempts.
 */
@Route
@PageTitle("###Bakery###")
public class LoginView extends LoginOverlay
		implements AfterNavigationObserver, BeforeEnterObserver {

	/**
	 * Constructs the login view with internationalized labels and descriptions.
	 */
	public LoginView() {
		LoginI18n i18n = LoginI18n.createDefault();
		i18n.setHeader(new LoginI18n.Header());
		i18n.getHeader().setTitle("###Bakery###");
		i18n.getHeader().setDescription(
				"admin@vaadin.com + admin\n" + "barista@vaadin.com + barista");
		i18n.setAdditionalInformation(null);
		i18n.setForm(new LoginI18n.Form());
		i18n.getForm().setSubmit("Sign in");
		i18n.getForm().setTitle("Sign in");
		i18n.getForm().setUsername("Email");
		i18n.getForm().setPassword("Password");
		setI18n(i18n);
		setForgotPasswordButtonVisible(false);
		setAction("login");
	}

	/**
	 * Checks if the user is already logged in before entering the view.
	 * If logged in, forwards the user to {@link StorefrontView}; otherwise opens the login overlay.
	 *
	 * @param event the before-enter event
	 */
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		if (SecurityUtils.isUserLoggedIn()) {
			event.forwardTo(StorefrontView.class);
		} else {
			setOpened(true);
		}
	}

	/**
	 * Displays an error on the login overlay if the "error" query parameter is present.
	 *
	 * @param event the after-navigation event
	 */
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
		setError(
				event.getLocation().getQueryParameters().getParameters().containsKey(
						"error"));
	}
}
