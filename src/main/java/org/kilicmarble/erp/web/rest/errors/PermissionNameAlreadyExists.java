package org.kilicmarble.erp.web.rest.errors;

public class PermissionNameAlreadyExists extends BadRequestAlertException {
    public PermissionNameAlreadyExists() {
        super(ErrorConstants.PERMISSION_ALREADY_EXISTS, "Permission name already in use!", "permissionManagement", "permissionExists");
    }
}
