/**
 * Factory class responsible for creating presenter beans used in the CRUD UI layer.
 * <p>
 * This configuration defines how presenter instances are created and injected
 * into the application context. By using prototype scope, a new presenter instance
 * is provided for each injection point, ensuring isolation of state between
 * different consumers.
 */
package com.vaadin.starter.bakery.ui.crud;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.entity.Order;
import com.vaadin.starter.bakery.backend.service.OrderService;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;

@Configuration
public class PresenterFactory {

	/**
	 * Creates a prototype-scoped {@link EntityPresenter} for managing {@link Order} entities
	 * in the {@link StorefrontView}.
	 * <p>
	 * The presenter coordinates between the {@link OrderService} (business logic layer)
	 * and the UI, while also considering the currently authenticated {@link CurrentUser}.
	 *
	 * @param crudService the service used to perform CRUD operations on {@link Order} entities
	 * @param currentUser the currently authenticated user
	 * @return a new instance of {@link EntityPresenter} configured for {@link Order}
	 */
	@Bean
	@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
	public EntityPresenter<Order, StorefrontView> orderEntityPresenter(
			OrderService crudService,
			CurrentUser currentUser) {
		return new EntityPresenter<>(crudService, currentUser);
	}

}
