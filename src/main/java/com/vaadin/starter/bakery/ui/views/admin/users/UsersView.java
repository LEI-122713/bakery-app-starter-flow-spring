package com.vaadin.starter.bakery.ui.views.admin.users;

import static com.vaadin.starter.bakery.ui.utils.BakeryConst.PAGE_USERS;

import javax.annotation.PostConstruct;
import javax.annotation.security.RolesAllowed;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.starter.bakery.backend.data.Role;
import com.vaadin.starter.bakery.ui.MainView;
import com.vaadin.starter.bakery.ui.components.GridComponent;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;

/**
 * View for managing application users in the admin panel.
 * <p>
 * This view displays a {@link GridComponent} containing user data
 * and is restricted to users with {@link Role#ADMIN} or {@link Role#BARISTA}.
 */
@Route(value = PAGE_USERS, layout = MainView.class)
@PageTitle(BakeryConst.TITLE_USERS)
@RolesAllowed({Role.ADMIN, Role.BARISTA})
//@AnyOfficeRoleAllowed
public class UsersView extends VerticalLayout {

	@Autowired
	private GridComponent grid;

	/**
	 * Initializes the UsersView by adding the grid component to the layout.
	 * This method is called after dependency injection is completed.
	 */
	@PostConstruct
	public void init() {
		add(grid);
	}
}
