package com.vaadin.starter.bakery.ui.views.admin.products;

import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.Role;
import com.vaadin.starter.bakery.backend.data.entity.Product;
import com.vaadin.starter.bakery.backend.service.ProductService;
import com.vaadin.starter.bakery.ui.MainView;
import com.vaadin.starter.bakery.ui.crud.AbstractBakeryCrudView;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;
import com.vaadin.starter.bakery.ui.utils.converters.CurrencyFormatter;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Currency;

import javax.annotation.security.RolesAllowed;

import static com.vaadin.starter.bakery.ui.utils.BakeryConst.PAGE_PRODUCTS;

/**
 * View for managing {@link Product} entities in the admin section.
 * <p>
 * This class extends {@link AbstractBakeryCrudView} and provides a CRUD UI
 * with a grid and form layout for products. Prices are formatted using
 * {@link CurrencyFormatter}.
 * <p>
 * Access is restricted to users with the {@link Role#ADMIN} role.
 */
@Route(value = PAGE_PRODUCTS, layout = MainView.class)
@PageTitle(BakeryConst.TITLE_PRODUCTS)
@RolesAllowed(Role.ADMIN)
public class ProductsView extends AbstractBakeryCrudView<Product> {

	private CurrencyFormatter currencyFormatter = new CurrencyFormatter();

	/**
	 * Constructs a new {@link ProductsView} with the given {@link ProductService}
	 * and {@link CurrentUser}.
	 *
	 * @param service     the product service for CRUD operations
	 * @param currentUser the currently authenticated user
	 */
	@Autowired
	public ProductsView(ProductService service, CurrentUser currentUser) {
		super(Product.class, service, new Grid<>(), createForm(), currentUser);
	}

	/**
	 * Creates a new empty {@link Product} instance.
	 *
	 * @return a new product
	 */
	@Override
	protected Product createItem() {
		return new Product();
	}

	/**
	 * Configures the columns of the product grid.
	 *
	 * @param grid the {@link Grid} to configure
	 */
	@Override
	protected void setupGrid(Grid<Product> grid) {
		grid.addColumn(Product::getName).setHeader("Product Name").setFlexGrow(10);
		grid.addColumn(p -> currencyFormatter.encode(p.getPrice())).setHeader("Unit Price");
	}

	/**
	 * Returns the base page route for this view.
	 *
	 * @return the base page string
	 */
	@Override
	protected String getBasePage() {
		return PAGE_PRODUCTS;
	}

	/**
	 * Creates the product form editor with fields for name and price.
	 *
	 * @return a {@link BinderCrudEditor} for products
	 */
	private static BinderCrudEditor<Product> createForm() {
		TextField name = new TextField("Product name");
		name.getElement().setAttribute("colspan", "2");

		TextField price = new TextField("Unit price");
		price.getElement().setAttribute("colspan", "2");

		FormLayout form = new FormLayout(name, price);

		BeanValidationBinder<Product> binder = new BeanValidationBinder<>(Product.class);
		binder.bind(name, "name");

		binder.forField(price).withConverter(new PriceConverter()).bind("price");
		price.setPattern("\\d+(\\.\\d?\\d?)?$");
		price.setPreventInvalidInput(true);

		String currencySymbol = Currency.getInstance(BakeryConst.APP_LOCALE).getSymbol();
		price.setPrefixComponent(new Span(currencySymbol));

		return new BinderCrudEditor<>(binder, form);
	}
}
