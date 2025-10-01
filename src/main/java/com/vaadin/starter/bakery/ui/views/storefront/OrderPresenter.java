package com.vaadin.starter.bakery.ui.views.storefront;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;

import com.vaadin.flow.component.Focusable;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.entity.Order;
import com.vaadin.starter.bakery.backend.service.OrderService;
import com.vaadin.starter.bakery.ui.crud.EntityPresenter;
import com.vaadin.starter.bakery.ui.dataproviders.OrdersGridDataProvider;
import com.vaadin.starter.bakery.ui.dataproviders.OrdersGridDataProvider.OrderFilter;
import com.vaadin.starter.bakery.ui.views.storefront.beans.OrderCardHeader;

import static com.vaadin.starter.bakery.ui.utils.BakeryConst.PAGE_STOREFRONT_ORDER_EDIT;

/**
 * Presenter class for the Storefront view handling order operations such as create, edit, review, save, and comments.
 * <p>
 * Manages headers for order cards, interacts with data providers, and handles navigation to order editor and details views.
 */
@SpringComponent
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class OrderPresenter {

	private OrderCardHeaderGenerator headersGenerator;
	private StorefrontView view;

	private final EntityPresenter<Order, StorefrontView> entityPresenter;
	private final OrdersGridDataProvider dataProvider;
	private final CurrentUser currentUser;
	private final OrderService orderService;

	@Autowired
	OrderPresenter(OrderService orderService, OrdersGridDataProvider dataProvider,
				   EntityPresenter<Order, StorefrontView> entityPresenter, CurrentUser currentUser) {
		this.orderService = orderService;
		this.entityPresenter = entityPresenter;
		this.dataProvider = dataProvider;
		this.currentUser = currentUser;
		headersGenerator = new OrderCardHeaderGenerator();
		headersGenerator.resetHeaderChain(false);
		dataProvider.setPageObserver(p -> headersGenerator.ordersRead(p.getContent()));
	}

	/**
	 * Initializes the presenter with the given Storefront view.
	 *
	 * @param view the StorefrontView instance
	 */
	void init(StorefrontView view) {
		this.entityPresenter.setView(view);
		this.view = view;
		view.getGrid().setDataProvider(dataProvider);
		view.getOpenedOrderEditor().setCurrentUser(currentUser.getUser());
		view.getOpenedOrderEditor().addCancelListener(e -> cancel());
		view.getOpenedOrderEditor().addReviewListener(e -> review());
		view.getOpenedOrderDetails().addSaveListenter(e -> save());
		view.getOpenedOrderDetails().addCancelListener(e -> cancel());
		view.getOpenedOrderDetails().addBackListener(e -> back());
		view.getOpenedOrderDetails().addEditListener(e -> edit());
		view.getOpenedOrderDetails().addCommentListener(e -> addComment(e.getMessage()));
	}

	/**
	 * Returns the header for the given order ID.
	 *
	 * @param id the order ID
	 * @return the corresponding OrderCardHeader
	 */
	OrderCardHeader getHeaderByOrderId(Long id) {
		return headersGenerator.get(id);
	}

	/**
	 * Updates the filter and resets header chain.
	 *
	 * @param filter       the filter string
	 * @param showPrevious whether to show previous orders
	 */
	public void filterChanged(String filter, boolean showPrevious) {
		headersGenerator.resetHeaderChain(showPrevious);
		dataProvider.setFilter(new OrderFilter(filter, showPrevious));
	}

	/**
	 * Navigates to an order by ID, optionally in edit mode.
	 *
	 * @param id   the order ID
	 * @param edit true to open in edit mode, false for view mode
	 */
	void onNavigation(Long id, boolean edit) {
		entityPresenter.loadEntity(id, e -> open(e, edit));
	}

	/**
	 * Creates a new order and opens the editor in edit mode.
	 */
	void createNewOrder() {
		open(entityPresenter.createNew(), true);
	}

	/**
	 * Cancels the current editor or details view.
	 */
	void cancel() {
		entityPresenter.cancel(this::close, () -> view.setOpened(true));
	}

	/**
	 * Closes the editor silently without notifications.
	 */
	void closeSilently() {
		entityPresenter.close();
		view.setOpened(false);
	}

	/**
	 * Navigates to the order editor in edit mode.
	 */
	void edit() {
		UI.getCurrent()
				.navigate(String.format(PAGE_STOREFRONT_ORDER_EDIT,
						entityPresenter.getEntity().getId()));
	}

	/**
	 * Returns from details view to main dialog view.
	 */
	void back() {
		view.setDialogElementsVisibility(true);
	}

	/**
	 * Performs review of the currently edited order, validating fields before displaying details.
	 */
	void review() {
		// Using collect instead of findFirst to assure all streams are
		// traversed, and every validation updates its view
		List<HasValue<?, ?>> fields = view.validate().collect(Collectors.toList());
		if (fields.isEmpty()) {
			if (entityPresenter.writeEntity()) {
				view.setDialogElementsVisibility(false);
				view.getOpenedOrderDetails().display(entityPresenter.getEntity(), true);
			}
		} else if (fields.get(0) instanceof Focusable) {
			((Focusable<?>) fields.get(0)).focus();
		}
	}

	/**
	 * Saves the current order and refreshes the data provider.
	 */
	void save() {
		entityPresenter.save(e -> {
			if (entityPresenter.isNew()) {
				view.showCreatedNotification();
				dataProvider.refreshAll();
			} else {
				view.showUpdatedNotification();
				dataProvider.refreshItem(e);
			}
			close();
		});
	}

	/**
	 * Adds a comment to the current order.
	 *
	 * @param comment the comment message
	 */
	void addComment(String comment) {
		if (entityPresenter.executeUpdate(e -> orderService.addComment(currentUser.getUser(), e, comment))) {
			// You can only add comments when in view mode, so reopening in that state.
			open(entityPresenter.getEntity(), false);
		}
	}

	private void open(Order order, boolean edit) {
		view.setDialogElementsVisibility(edit);
		view.setOpened(true);

		if (edit) {
			view.getOpenedOrderEditor().read(order, entityPresenter.isNew());
		} else {
			view.getOpenedOrderDetails().display(order, false);
		}
	}

	private void close() {
		view.getOpenedOrderEditor().close();
		view.setOpened(false);
		view.navigateToMainView();
		entityPresenter.close();
	}
}
