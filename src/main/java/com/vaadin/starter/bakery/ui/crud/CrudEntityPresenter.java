package com.vaadin.starter.bakery.ui.crud;

import com.vaadin.starter.bakery.app.HasLogger;
import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.entity.AbstractEntity;
import com.vaadin.starter.bakery.backend.service.CrudService;
import com.vaadin.starter.bakery.backend.service.UserFriendlyDataException;
import com.vaadin.starter.bakery.ui.utils.messages.CrudErrorMessage;
import com.vaadin.starter.bakery.ui.views.HasNotifications;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;

import javax.persistence.EntityNotFoundException;
import javax.validation.ConstraintViolationException;
import java.util.function.Consumer;

/**
 * A presenter class that encapsulates the business logic for CRUD (Create, Read, Update, Delete)
 * operations on entities within the Bakery application.
 * <p>
 * This class acts as an intermediary between the UI view and the backend {@link CrudService},
 * handling common error scenarios and translating them into user-friendly notifications.
 * It also ensures that the current user context is passed to service methods for auditing
 * or security purposes.
 * </p>
 * <p>
 * Errors such as data integrity violations, optimistic locking conflicts, validation failures,
 * and entity not found exceptions are caught and displayed via the {@link HasNotifications}
 * interface implemented by the associated view.
 * </p>
 *
 * @param <E> the type of entity managed by this presenter; must extend {@link AbstractEntity}
 * @author Vaadin Ltd
 * @since 1.0
 */
public class CrudEntityPresenter<E extends AbstractEntity> implements HasLogger {

	private final CrudService<E> crudService;
	private final CurrentUser currentUser;
	private final HasNotifications view;

	/**
	 * Constructs a new {@code CrudEntityPresenter}.
	 *
	 * @param crudService the service used to perform CRUD operations on entities
	 * @param currentUser the currently authenticated user (used for audit trails or ownership checks)
	 * @param view        the UI view that implements {@link HasNotifications} to display messages
	 * @throws IllegalArgumentException if any argument is {@code null}
	 */
	public CrudEntityPresenter(CrudService<E> crudService, CurrentUser currentUser, HasNotifications view) {
		this.crudService = crudService;
		this.currentUser = currentUser;
		this.view = view;
	}

	/**
	 * Attempts to delete the given entity.
	 * <p>
	 * On success, the {@code onSuccess} callback is invoked. On failure (e.g., due to referential
	 * integrity constraints or concurrent modification), a user-friendly error notification is shown
	 * and the {@code onFail} callback is invoked.
	 * </p>
	 *
	 * @param entity    the entity to delete
	 * @param onSuccess callback executed if deletion succeeds
	 * @param onFail    callback executed if deletion fails
	 */
	public void delete(E entity, Consumer<E> onSuccess, Consumer<E> onFail) {
		if (executeOperation(() -> crudService.delete(currentUser.getUser(), entity))) {
			onSuccess.accept(entity);
		} else {
			onFail.accept(entity);
		}
	}

	/**
	 * Attempts to save (create or update) the given entity.
	 * <p>
	 * On success, the {@code onSuccess} callback is invoked. On failure (e.g., validation errors,
	 * optimistic locking conflicts, or business rule violations), an appropriate error message
	 * is shown and the {@code onFail} callback is invoked.
	 * </p>
	 *
	 * @param entity    the entity to save
	 * @param onSuccess callback executed if saving succeeds
	 * @param onFail    callback executed if saving fails
	 */
	public void save(E entity, Consumer<E> onSuccess, Consumer<E> onFail) {
		if (executeOperation(() -> saveEntity(entity))) {
			onSuccess.accept(entity);
		} else {
			onFail.accept(entity);
		}
	}

	/**
	 * Executes the given operation and handles known exceptions by showing user-friendly messages.
	 * <p>
	 * Returns {@code true} if the operation completed successfully, {@code false} if an exception
	 * was caught and handled.
	 * </p>
	 *
	 * @param operation the operation to execute (e.g., save or delete)
	 * @return {@code true} if successful, {@code false} if an error occurred and was handled
	 */
	private boolean executeOperation(Runnable operation) {
		try {
			operation.run();
			return true;
		} catch (UserFriendlyDataException e) {
			// Commit failed because of application-level data constraints
			consumeError(e, e.getMessage(), true);
		} catch (DataIntegrityViolationException e) {
			// Commit failed because of database-level constraints (e.g., foreign key violations)
			consumeError(e, CrudErrorMessage.OPERATION_PREVENTED_BY_REFERENCES, true);
		} catch (OptimisticLockingFailureException e) {
			// Concurrent modification detected (e.g., another user updated the same entity)
			consumeError(e, CrudErrorMessage.CONCURRENT_UPDATE, true);
		} catch (EntityNotFoundException e) {
			// Entity was deleted or never existed
			consumeError(e, CrudErrorMessage.ENTITY_NOT_FOUND, false);
		} catch (ConstraintViolationException e) {
			// Bean Validation (JSR-380) constraints were violated (e.g., @NotNull, @Size)
			consumeError(e, CrudErrorMessage.REQUIRED_FIELDS_MISSING, false);
		}
		return false;
	}

	/**
	 * Logs the given exception at debug level and shows a notification in the UI.
	 *
	 * @param e            the exception that occurred
	 * @param message      the user-friendly message to display
	 * @param isPersistent whether the notification should remain visible until dismissed
	 */
	private void consumeError(Exception e, String message, boolean isPersistent) {
		getLogger().debug(message, e);
		view.showNotification(message, isPersistent);
	}

	/**
	 * Delegates the save operation to the CRUD service, including the current user for auditing.
	 *
	 * @param entity the entity to save
	 */
	private void saveEntity(E entity) {
		crudService.save(currentUser.getUser(), entity);
	}

	/**
	 * Loads an entity by its ID and passes it to the success callback if found.
	 * <p>
	 * If the entity does not exist or an error occurs during loading, an error notification
	 * is shown and the method returns {@code false}.
	 * </p>
	 *
	 * @param id        the ID of the entity to load
	 * @param onSuccess callback to receive the loaded entity
	 * @return {@code true} if the entity was loaded successfully, {@code false} otherwise
	 */
	public boolean loadEntity(Long id, Consumer<E> onSuccess) {
		return executeOperation(() -> onSuccess.accept(crudService.load(id)));
	}
}