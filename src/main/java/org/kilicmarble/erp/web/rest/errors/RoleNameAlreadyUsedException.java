package org.kilicmarble.erp.web.rest.errors;

public class RoleNameAlreadyUsedException extends BadRequestAlertException {
    public RoleNameAlreadyUsedException() {
        super("rolenameExists", "role", "roleNameAlreadyUsed");
    }
}
