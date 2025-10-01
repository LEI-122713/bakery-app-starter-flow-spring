package com.vaadin.starter.bakery.ui.crud;

import java.util.function.UnaryOperator;

import javax.persistence.EntityNotFoundException;
import javax.validation.ConstraintViolationException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;

import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.shared.Registration;
import com.vaadin.starter.bakery.app.HasLogger;
import com.vaadin.starter.bakery.app.security.CurrentUser;
import com.vaadin.starter.bakery.backend.data.entity.AbstractEntity;
import com.vaadin.starter.bakery.backend.data.entity.util.EntityUtil;
import com.vaadin.starter.bakery.backend.service.CrudService;
import com.vaadin.starter.bakery.backend.service.UserFriendlyDataException;
import com.vaadin.starter.bakery.ui.utils.messages.CrudErrorMessage;
import com.vaadin.starter.bakery.ui.utils.messages.Message;
import com.vaadin.starter.bakery.ui.views.EntityView;

/**
 * A presenter that handles CRUD operations (Create, Read, Update, Delete) for entities.
 * <p>
 * It coordinates between the {@link CrudService} backend layer and the {@link EntityView} UI,
 * while managing confirmation dialogs, validation, optimistic locking,
 * and user-friendly error handling.
 *
 * @param <T> the type of entity being managed
 * @param <V> the type of view that displays and edits the entity
 */
public class EntityPresenter<T extends AbstractEntity, V extends EntityView<T>>
		implements HasLogger {

	private CrudService<T> crudService;
	private CurrentUser currentUser;
	private V view;
	private EntityPresenterState<T> state = new EntityPresenterState<T>();

	/**
	 * Creates a new {@code EntityPresenter}.
	 *
	 * @param crudService the service used to perform CRUD operations
	 * @param currentUser the currently authenticated user
	 */
	public EntityPresenter(CrudService<T> crudService, CurrentUser currentUser) {
		this.crudService = crudService;
		this.currentUser = currentUser;
	}

	/**
	 * Sets the view associated with this presenter.
	 *
	 * @param view the view to set
	 */
	public void setView(V view) {
		this.view = view;
	}

	/**
	 * Returns the view associated with this presenter.
	 *
	 * @return the view
	 */
	public V getView() {
		return view;
	}

	/**
	 * Deletes the current entity, after confirming with the user if necessary.
	 *
	 * @param onSuccess callback executed if the delete succeeds
	 */
	public void delete(CrudOperationListener<T> onSuccess) {
		Message CONFIRM_DELETE = Message.CONFIRM_DELETE.createMessage();
		confirmIfNecessaryAndExecute(true, CONFIRM_DELETE, () -> {
			if (executeOperation(() -> crudService.delete(currentUser.getUser(),
					state.getEntity()))) {
				onSuccess.execute(state.getEntity());
			}
		}, () -> {
		});
	}

	/**
	 * Saves the current entity.
	 *
	 * @param onSuccess callback executed if the save succeeds
	 */
	public void save(CrudOperationListener<T> onSuccess) {
		if (executeOperation(() -> saveEntity())) {
			onSuccess.execute(state.getEntity());
		}
	}

	/**
	 * Applies an update function to the current entity and persists the change.
	 *
	 * @param updater function that modifies the entity
	 * @return {@code true} if the update succeeded, {@code false} otherwise
	 */
	public boolean executeUpdate(UnaryOperator<T> updater) {
		return executeOperation(() -> {
			state.updateEntity(updater.apply(getEntity()), isNew());
		});
	}

	/**
	 * Executes a CRUD operation with error handling and user feedback.
	 *
	 * @param operation the operation to execute
	 * @return {@code true} if the operation succeeded, {@code false} otherwise
	 */
	private boolean executeOperation(Runnable operation) {
		try {
			operation.run();
			return true;
		} catch (UserFriendlyDataException e) {
			consumeError(e, e.getMessage(), true);
		} catch (DataIntegrityViolationException e) {
			consumeError(e, CrudErrorMessage.OPERATION_PREVENTED_BY_REFERENCES, true);
		} catch (OptimisticLockingFailureException e) {
			consumeError(e, CrudErrorMessage.CONCURRENT_UPDATE, true);
		} catch (EntityNotFoundException e) {
			consumeError(e, CrudErrorMessage.ENTITY_NOT_FOUND, false);
		} catch (ConstraintViolationException e) {
			consumeError(e, CrudErrorMessage.REQUIRED_FIELDS_MISSING, false);
		}
		return false;
	}

	/**
	 * Logs and shows an error message in the view.
	 *
	 * @param e           the exception that occurred
	 * @param message     the error message to display
	 * @param isPersistent whether the error persists across operations
	 */
	private void consumeError(Exception e, String message, boolean isPersistent) {
		getLogger().debug(message, e);
		view.showError(message, isPersistent);
	}

	/**
	 * Saves the current entity using the {@link CrudService}.
	 */
	private void saveEntity() {
		state.updateEntity(
				crudService.save(currentUser.getUser(), state.getEntity()),
				isNew());
	}

	/**
	 * Writes the entity’s values from the view.
	 *
	 * @return {@code true} if the write succeeded, {@code false} otherwise
	 */
	public boolean writeEntity() {
		try {
			view.write(state.getEntity());
			return true;
		} catch (ValidationException e) {
			view.showError(CrudErrorMessage.REQUIRED_FIELDS_MISSING, false);
			return false;
		} catch (NullPointerException e) {
			return false;
		}
	}

	/**
	 * Clears the current state and resets the view.
	 */
	public void close() {
		state.clear();
		view.clear();
	}

	/**
	 * Cancels the current operation, confirming with the user if there are unsaved changes.
	 *
	 * @param onConfirmed action to perform if cancellation is confirmed
	 * @param onCancelled action to perform if cancellation is declined
	 */
	public void cancel(Runnable onConfirmed, Runnable onCancelled) {
		confirmIfNecessaryAndExecute(
				view.isDirty(),
				Message.UNSAVED_CHANGES.createMessage(state.getEntityName()),
				() -> {
					view.clear();
					onConfirmed.run();
				}, onCancelled);
	}

	private void confirmIfNecessaryAndExecute(
			boolean needsConfirmation, Message message, Runnable onConfirmed,
			Runnable onCancelled) {
		if (needsConfirmation) {
			showConfirmationRequest(message, onConfirmed, onCancelled);
		} else {
			onConfirmed.run();
		}
	}

	private void showConfirmationRequest(
			Message message, Runnable onOk, Runnable onCancel) {
		view.getConfirmDialog().setText(message.getMessage());
		view.getConfirmDialog().setHeader(message.getCaption());
		view.getConfirmDialog().setCancelText(message.getCancelText());
		view.getConfirmDialog().setConfirmText(message.getOkText());
		view.getConfirmDialog().setOpened(true);

		final Registration okRegistration =
				view.getConfirmDialog().addConfirmListener(e -> onOk.run());
		final Registration cancelRegistration =
				view.getConfirmDialog().addCancelListener(e -> onCancel.run());
		state.updateRegistration(okRegistration, cancelRegistration);
	}

	/**
	 * Loads an entity by its identifier.
	 *
	 * @param id        the identifier of the entity
	 * @param onSuccess callback executed if the entity is loaded successfully
	 * @return {@code true} if the load succeeded, {@code false} otherwise
	 */
	public boolean loadEntity(Long id, CrudOperationListener<T> onSuccess) {
		return executeOperation(() -> {
			state.updateEntity(crudService.load(id), false);
			onSuccess.execute(state.getEntity());
		});
	}

	/**
	 * Creates a new entity instance.
	 *
	 * @return the newly created entity
	 */
	public T createNew() {
		state.updateEntity(crudService.createNew(currentUser.getUser()), true);
		return state.getEntity();
	}

	/**
	 * Returns the current entity being edited or viewed.
	 *
	 * @return the entity
	 */
	public T getEntity() {
		return state.getEntity();
	}

	/**
	 * Returns whether the current entity is new and has not been persisted yet.
	 *
	 * @return {@code true} if the entity is new, {@code false} otherwise
	 */
	public boolean isNew() {
		return state.isNew();
	}

	/**
	 * Listener interface for CRUD operation callbacks.
	 *
	 * @param <T> the type of entity involved in the operation
	 */
	@FunctionalInterface
	public interface CrudOperationListener<T> {
		/**
		 * Called when the operation succeeds.
		 *
		 * @param entity the entity involved in the operation
		 */
		void execute(T entity);
	}
}

/**
 * Holds state variables for an {@link EntityPresenter}, such as the current entity,
 * entity name, dialog registrations, and whether the entity is new.
 *
 * @param <T> the type of entity being managed
 */
class EntityPresenterState<T extends AbstractEntity> {

	private T entity;
	private String entityName;
	private Registration okRegistration;
	private Registration cancelRegistration;
	private boolean isNew = false;

	/**
	 * Updates the current entity and entity metadata.
	 *
	 * @param entity the entity
	 * @param isNew  whether the entity is newly created
	 */
	void updateEntity(T entity, boolean isNew) {
		this.entity = entity;
		this.entityName = EntityUtil.getName(this.entity.getClass());
		this.isNew = isNew;
	}

	/**
	 * Updates dialog event registrations, removing old ones if necessary.
	 *
	 * @param okRegistration     the confirm dialog registration
	 * @param cancelRegistration the cancel dialog registration
	 */
	void updateRegistration(
			Registration okRegistration, Registration cancelRegistration) {
		clearRegistration(this.okRegistration);
		clearRegistration(this.cancelRegistration);
		this.okRegistration = okRegistration;
		this.cancelRegistration = cancelRegistration;
	}

	/**
	 * Clears the current entity, metadata, and dialog registrations.
	 */
	void clear() {
		this.entity = null;
		this.entityName = null;
		this.isNew = false;
		updateRegistration(null, null);
	}

	private void clearRegistration(Registration registration) {
		if (registration != null) {
			registration.remove();
		}
	}

	/**
	 * Returns the current entity.
	 *
	 * @return the entity
	 */
	public T getEntity() {
		return entity;
	}

	/**
	 * Returns the name of the current entity type.
	 *
	 * @return the entity name
	 */
	public String getEntityName() {
		return entityName;
	}

	/**
	 * Returns whether the current entity is new.
	 *
	 * @return {@code true} if the entity is new, {@code false} otherwise
	 */
	public boolean isNew() {
		return isNew;
	}
}
