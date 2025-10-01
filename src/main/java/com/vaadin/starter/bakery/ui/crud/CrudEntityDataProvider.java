package com.vaadin.starter.bakery.ui.crud;

import java.util.List;

import com.vaadin.starter.bakery.backend.data.entity.AbstractEntity;
import com.vaadin.starter.bakery.backend.service.FilterableCrudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.vaadin.artur.spring.dataprovider.FilterablePageableDataProvider;

import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.data.provider.QuerySortOrder;
import com.vaadin.flow.data.provider.QuerySortOrderBuilder;

/**
 * A data provider that integrates a {@link FilterableCrudService} with Vaadin's
 * data binding system to enable server-side paging, sorting, and filtering.
 * <p>
 * This provider is designed for use with entity lists in CRUD views (e.g., in a {@link com.vaadin.flow.component.grid.Grid}).
 * It delegates data retrieval and counting to the given {@code crudService}.
 * </p>
 * <p>
 * <strong>Sorting:</strong> By default, results are sorted by the {@code id} field in ascending order
 * when no explicit sort order is provided by the UI component.
 * </p>
 * <p>
 * <strong>Limitation:</strong> The total item count is cast to {@code int}. This assumes the total number
 * of entities will not exceed {@link Integer#MAX_VALUE} (2,147,483,647). This is acceptable for typical
 * applications like the Bakery starter but may not scale to very large datasets.
 * </p>
 *
 * @param <T> the type of entity managed; must extend {@link AbstractEntity}
 * @author Vaadin Ltd
 * @since 1.0
 */
public class CrudEntityDataProvider<T extends AbstractEntity> extends FilterablePageableDataProvider<T, String> {

	private final FilterableCrudService<T> crudService;
	private List<QuerySortOrder> defaultSortOrders;

	/**
	 * Constructs a new data provider using the specified service.
	 *
	 * @param crudService the backend service used to fetch and count entities; must not be null
	 */
	public CrudEntityDataProvider(FilterableCrudService<T> crudService) {
		this.crudService = crudService;
		setSortOrders();
	}

	private void setSortOrders() {
		QuerySortOrderBuilder builder = new QuerySortOrderBuilder();
		builder.thenAsc("id");
		defaultSortOrders = builder.build();
	}

	/**
	 * Fetches a page of entities matching the optional filter, respecting pagination and sorting.
	 *
	 * @param query the query containing an optional filter string and sort orders
	 * @param pageable the pagination and sorting instructions
	 * @return a page of entities from the backend service
	 */
	@Override
	protected Page<T> fetchFromBackEnd(Query<T, String> query, Pageable pageable) {
		return crudService.findAnyMatching(query.getFilter(), pageable);
	}

	/**
	 * Returns the default sort order applied when the UI does not specify one.
	 * <p>
	 * Sorts by {@code id} in ascending order to ensure consistent ordering.
	 * </p>
	 *
	 * @return a list containing one sort order: ascending by "id"
	 */
	@Override
	protected List<QuerySortOrder> getDefaultSortOrders() {
		return defaultSortOrders;
	}

	/**
	 * Returns the total number of entities matching the current filter.
	 * <p>
	 * <strong>Warning:</strong> The count returned by the service (a {@code long}) is cast to {@code int}.
	 * This may lead to incorrect counts if the actual number exceeds {@link Integer#MAX_VALUE}.
	 * </p>
	 *
	 * @param query the query containing the current filter (may be null or empty)
	 * @return the number of matching entities, as an {@code int}
	 */
	@Override
	protected int sizeInBackEnd(Query<T, String> query) {
		// Safe for demo/small apps; not suitable for very large datasets
		return (int) crudService.countAnyMatching(query.getFilter());
	}
}