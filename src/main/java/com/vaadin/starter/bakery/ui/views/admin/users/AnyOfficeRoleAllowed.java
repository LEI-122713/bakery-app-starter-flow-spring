package com.vaadin.starter.bakery.ui.views.admin.users;

import javax.annotation.security.RolesAllowed;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.vaadin.starter.bakery.backend.data.Role;

/**
 * Custom annotation to restrict access to classes (typically views)
 * to users having any office-related role.
 * <p>
 * Currently, this annotation limits access to {@link Role#ADMIN}.
 * It combines {@link RolesAllowed} with a specific set of roles and can
 * be applied at the class level.
 */
@RolesAllowed({Role.ADMIN})
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface AnyOfficeRoleAllowed {
}
