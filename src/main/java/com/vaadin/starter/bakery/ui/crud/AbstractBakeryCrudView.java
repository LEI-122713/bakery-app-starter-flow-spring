package com.vaadin.starter.bakery.ui.crud;

import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.OptionalParameter;
import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.entity.AbstractEntity;
import com.vaadin.starter.bakery.backend.data.entity.util.EntityUtil;
import com.vaadin.starter.bakery.backend.service.FilterableCrudService;
import com.vaadin.starter.bakery.ui.components.SearchBar;
import com.vaadin.starter.bakery.ui.utils.TemplateUtil;
import com.vaadin.starter.bakery.ui.views.HasNotifications;

import java.util.function.Consumer;

/**
 * An abstract base class for CRUD (Create, Read, Update, Delete) views in the Bakery application.
 * <p>
 * This class provides a consistent structure for entity management views by integrating:
 * <ul>
 *   <li>A {@link SearchBar} for filtering entities</li>
 *   <li>A {@link Crud} component for editing and managing entities</li>
 *   <li>URL-based navigation using entity IDs as path parameters</li>
 *   <li>User notifications via the {@link HasNotifications} interface</li>
 *   <li>Security context via {@link CurrentUser}</li>
 * </ul>
 * </p>
 * <p>
 * Subclasses must implement abstract methods to define the entity-specific behavior,
 * such as grid configuration, item creation, and base navigation URL.
 * </p>
 *
 * @param <E> the type of entity managed by this view; must extend {@link AbstractEntity}
 * @author Vaadin Ltd
 * @since 1.0
 */
public abstract class AbstractBakeryCrudView<E extends AbstractEntity> extends VerticalLayout
        implements HasUrlParameter<Long>, HasNotifications {

    private static final String DISCARD_MESSAGE = "There are unsaved modifications to the %s. Discard changes?";
    private static final String DELETE_MESSAGE = "Are you sure you want to delete the selected %s? This action cannot be undone.";

    private final CrudEntityPresenter<E> entityPresenter;

    private final Crud<E> crud;

    /**
     * Returns the base URL path for this CRUD view (e.g., "users", "products").
     * <p>
     * Used to construct navigation URLs when opening or closing the editor form.
     * </p>
     *
     * @return the base page path (without leading or trailing slashes)
     */
    protected abstract String getBasePage();

    /**
     * Configures the {@link Grid} used to display entities.
     * <p>
     * Subclasses should define columns, sorting, and other grid-specific settings here.
     * The grid is already initialized with a {@link CrudEntityDataProvider} and has
     * selection mode set to {@code NONE}.
     * </p>
     *
     * @param grid the grid instance to configure
     */
    protected abstract void setupGrid(Grid<E> grid);

    /**
     * Creates a new, empty instance of the entity type managed by this view.
     * <p>
     * This method is called when the user clicks the "New" button to start creating
     * a new entity.
     * </p>
     *
     * @return a new instance of {@code E}
     */
    protected abstract E createItem();

    /**
     * Constructs a new {@code AbstractBakeryCrudView}.
     * <p>
     * Initializes the layout, configures the {@link Crud} component with localized
     * labels and confirmation messages, sets up a searchable data provider,
     * and wires event listeners to the {@link CrudEntityPresenter} for business logic.
     * </p>
     *
     * @param beanType the class of the entity type {@code E}
     * @param service the service used to load, save, and delete entities
     * @param grid the pre-configured grid for displaying entities
     * @param editor the editor component used to create/edit entities
     * @param currentUser the currently authenticated user (for security/auditing)
     * @throws IllegalArgumentException if any required parameter is {@code null}
     */
    public AbstractBakeryCrudView(Class<E> beanType, FilterableCrudService<E> service,
                                  Grid<E> grid, CrudEditor<E> editor, CurrentUser currentUser) {
        setHeightFull();
        setPadding(false);
        setSpacing(false);

        crud = new Crud<>(beanType, grid, editor);

        grid.setSelectionMode(Grid.SelectionMode.NONE);

        CrudI18n crudI18n = CrudI18n.createDefault();
        String entityName = EntityUtil.getName(beanType);
        crudI18n.setNewItem("New " + entityName);
        crudI18n.setEditItem("Edit " + entityName);
        crudI18n.setEditLabel("Edit " + entityName);
        crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, entityName));
        crudI18n.getConfirm().getDelete().setContent(String.format(DELETE_MESSAGE, entityName));
        crudI18n.setDeleteItem("Delete");
        crud.setI18n(crudI18n);
        crud.setToolbarVisible(false);
        crud.setHeightFull();

        CrudEntityDataProvider<E> dataProvider = new CrudEntityDataProvider<>(service);
        grid.setDataProvider(dataProvider);
        setupGrid(grid);
        Crud.addEditColumn(grid);

        entityPresenter = new CrudEntityPresenter<>(service, currentUser, this);

        SearchBar searchBar = new SearchBar();
        searchBar.setActionText("New " + entityName);
        searchBar.setPlaceHolder("Search");
        searchBar.addFilterChangeListener(e -> dataProvider.setFilter(searchBar.getFilter()));
        searchBar.getActionButton().getElement().setAttribute("new-button", true);
        searchBar.addActionClickListener(e -> {
            crud.edit(createItem(), Crud.EditMode.NEW_ITEM);
        });

        setupCrudEventListeners(entityPresenter);

        add(searchBar, crud);
    }

    /**
     * Registers event listeners on the {@link Crud} component to delegate CRUD operations
     * to the {@link CrudEntityPresenter}.
     * <p>
     * Handles edit, cancel, save, and delete actions with appropriate success/failure callbacks.
     * On success, navigation is triggered to reflect the current state (e.g., close editor or show edited item).
     * </p>
     *
     * @param entityPresenter the presenter responsible for business logic and service calls
     */
    private void setupCrudEventListeners(CrudEntityPresenter<E> entityPresenter) {
        Consumer<E> onSuccess = entity -> navigateToEntity(null);
        Consumer<E> onFail = entity -> {
            throw new RuntimeException("The operation could not be performed.");
        };

        crud.addEditListener(e ->
                entityPresenter.loadEntity(e.getItem().getId(),
                        entity -> navigateToEntity(entity.getId().toString())));

        crud.addCancelListener(e -> navigateToEntity(null));

        crud.addSaveListener(e ->
                entityPresenter.save(e.getItem(), onSuccess, onFail));

        crud.addDeleteListener(e ->
                entityPresenter.delete(e.getItem(), onSuccess, onFail));
    }

    /**
     * Navigates to the appropriate URL based on the given entity ID.
     * <p>
     * If {@code id} is {@code null}, navigates to the list view (closes the editor).
     * Otherwise, navigates to the editor view for the entity with the given ID.
     * </p>
     *
     * @param id the ID of the entity to edit, or {@code null} to show the list view
     */
    protected void navigateToEntity(String id) {
        getUI().ifPresent(ui -> ui.navigate(TemplateUtil.generateLocation(getBasePage(), id)));
    }

    /**
     * Handles URL parameter changes (e.g., when navigating to {@code /users/123}).
     * <p>
     * If an ID is present in the URL, loads the corresponding entity and opens it in the editor.
     * If no ID is present, closes the editor and shows the list view.
     * </p>
     *
     * @param event the navigation event
     * @param id the optional entity ID from the URL path; {@code null} if not present
     */
    @Override
    public void setParameter(BeforeEvent event, @OptionalParameter Long id) {
        if (id != null) {
            E item = crud.getEditor().getItem();
            if (item != null && id.equals(item.getId())) {
                return;
            }
            entityPresenter.loadEntity(id, entity -> crud.edit(entity, Crud.EditMode.EXISTING_ITEM));
        } else {
            crud.setOpened(false);
        }
    }
}