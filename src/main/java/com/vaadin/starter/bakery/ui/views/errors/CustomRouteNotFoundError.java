package com.vaadin.starter.bakery.ui.views.errors;

import javax.servlet.http.HttpServletResponse;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.dom.ElementFactory;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ErrorParameter;
import com.vaadin.flow.router.NotFoundException;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RouteNotFoundError;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.starter.bakery.ui.MainView;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;

/**
 * Custom 404 error page shown when a route is not found in the application.
 * <p>
 * Extends {@link RouteNotFoundError} and provides a message with a link
 * to the front page. Sets the HTTP response status code to 404.
 */
@ParentLayout(MainView.class)
@PageTitle(BakeryConst.TITLE_NOT_FOUND)
public class CustomRouteNotFoundError extends RouteNotFoundError {

	/**
	 * Constructs the custom 404 error view.
	 * Adds a message and a clickable link to navigate back to the front page.
	 */
	public CustomRouteNotFoundError() {
		RouterLink link = Component.from(
				ElementFactory.createRouterLink("", "Go to the front page."),
				RouterLink.class);
		getElement().appendChild(new Text("Oops you hit a 404. ").getElement(), link.getElement());
	}

	/**
	 * Sets the HTTP status code to 404 (Not Found) when this error page is shown.
	 *
	 * @param event the navigation event that triggered the error
	 * @param parameter the error parameter containing the exception
	 * @return the HTTP status code 404
	 */
	@Override
	public int setErrorParameter(BeforeEnterEvent event, ErrorParameter<NotFoundException> parameter) {
		return HttpServletResponse.SC_NOT_FOUND;
	}
}
