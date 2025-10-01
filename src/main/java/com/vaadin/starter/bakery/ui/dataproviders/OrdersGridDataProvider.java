package com.vaadin.starter.bakery.ui.dataproviders;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.vaadin.artur.spring.dataprovider.FilterablePageableDataProvider;

import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.provider.QuerySortOrder;
import com.vaadin.flow.data.provider.QuerySortOrderBuilder;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;
import com.vaadin.starter.bakery.backend.data.entity.Order;
import com.vaadin.starter.bakery.backend.service.OrderService;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;

/**
 * Data provider for the {@link Order} entity, supporting pagination, sorting,
 * and filtering. It integrates with Vaadin's data provider system and
 * fetches order data from the {@link OrderService}.
 * <p>
 * The provider allows filtering orders by search string and whether to show
 * previous orders. It also uses default sorting defined in {@link BakeryConst}.
 */
@SpringComponent
@UIScope
public class OrdersGridDataProvider extends FilterablePageableDataProvider<Order, OrdersGridDataProvider.OrderFilter> {

	/**
	 * A filter class that encapsulates filtering options for orders.
	 * It includes a text-based filter string and a flag indicating
	 * whether to include previous orders.
	 */
	public static class OrderFilter implements Serializable {
		private String filter;
		private boolean showPrevious;

		/**
		 * Gets the filter string used for matching orders.
		 *
		 * @return the filter string
		 */
		public String getFilter() {
			return filter;
		}

		/**
		 * Checks whether previous orders should be included in the results.
		 *
		 * @return {@code true} if previous orders are included, otherwise {@code false}
		 */
		public boolean isShowPrevious() {
			return showPrevious;
		}

		/**
		 * Creates a new filter with the given parameters.
		 *
		 * @param filter       the search filter string
		 * @param showPrevious whether to include previous orders
		 */
		public OrderFilter(String filter, boolean showPrevious) {
			this.filter = filter;
			this.showPrevious = showPrevious;
		}

		/**
		 * Provides an empty filter that matches all orders and does not show previous orders.
		 *
		 * @return an empty {@link OrderFilter}
		 */
		public static OrderFilter getEmptyFilter() {
			return new OrderFilter("", false);
		}
	}

	private final OrderService orderService;
	private List<QuerySortOrder> defaultSortOrders;
	private Consumer<Page<Order>> pageObserver;

	/**
	 * Constructs a new {@link OrdersGridDataProvider} using the given {@link OrderService}.
	 * Initializes the default sort order.
	 *
	 * @param orderService the service used to access order data
	 */
	@Autowired
	public OrdersGridDataProvider(OrderService orderService) {
		this.orderService = orderService;
		setSortOrders(BakeryConst.DEFAULT_SORT_DIRECTION, BakeryConst.ORDER_SORT_FIELDS);
	}

	/**
	 * Sets the default sort order for the data provider based on the given direction and properties.
	 *
	 * @param direction  the sort direction
	 * @param properties the properties to sort by
	 */
	private void setSortOrders(Sort.Direction direction, String[] properties) {
		QuerySortOrderBuilder builder = new QuerySortOrderBuilder();
		for (String property : properties) {
			if (direction.isAscending()) {
				builder.thenAsc(property);
			} else {
				builder.thenDesc(property);
			}
		}
		defaultSortOrders = builder.build();
	}

	/**
	 * Fetches a page of orders from the backend, applying filtering and pagination.
	 *
	 * @param query    the Vaadin query containing filter and sort information
	 * @param pageable the Spring Data pageable configuration
	 * @return a page of {@link Order} entities
	 */
	@Override
	protected Page<Order> fetchFromBackEnd(Query<Order, OrderFilter> query, Pageable pageable) {
		OrderFilter filter = query.getFilter().orElse(OrderFilter.getEmptyFilter());
		Page<Order> page = orderService.findAnyMatchingAfterDueDate(
				Optional.ofNullable(filter.getFilter()),
				getFilterDate(filter.isShowPrevious()), pageable);
		if (pageObserver != null) {
			pageObserver.accept(page);
		}
		return page;
	}

	/**
	 * Returns the default sort orders to be applied when no custom sorting is provided.
	 *
	 * @return the default sort orders
	 */
	@Override
	protected List<QuerySortOrder> getDefaultSortOrders() {
		return defaultSortOrders;
	}

	/**
	 * Computes the number of orders matching the current filter in the backend.
	 *
	 * @param query the Vaadin query containing filter information
	 * @return the number of matching orders
	 */
	@Override
	protected int sizeInBackEnd(Query<Order, OrderFilter> query) {
		OrderFilter filter = query.getFilter().orElse(OrderFilter.getEmptyFilter());
		return (int) orderService.countAnyMatchingAfterDueDate(
				Optional.ofNullable(filter.getFilter()), getFilterDate(filter.isShowPrevious()));
	}

	/**
	 * Determines the cutoff date for filtering based on whether previous orders should be shown.
	 *
	 * @param showPrevious whether to show previous orders
	 * @return an {@link Optional} containing the filter date, or empty if all orders should be included
	 */
	private Optional<LocalDate> getFilterDate(boolean showPrevious) {
		if (showPrevious) {
			return Optional.empty();
		}
		return Optional.of(LocalDate.now().minusDays(1));
	}

	/**
	 * Sets a page observer that will be called whenever a new page is fetched.
	 *
	 * @param pageObserver a consumer of {@link Page} objects
	 */
	public void setPageObserver(Consumer<Page<Order>> pageObserver) {
		this.pageObserver = pageObserver;
	}

	/**
	 * Gets the unique identifier for the given order.
	 *
	 * @param item the order entity
	 * @return the order ID
	 */
	@Override
	public Object getId(Order item) {
		return item.getId();
	}
}
