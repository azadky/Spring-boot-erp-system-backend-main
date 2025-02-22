package org.kilicmarble.erp.web.rest.errors;

public class EmailAlreadyUsedException extends BadRequestAlertException {


    public EmailAlreadyUsedException() {
        super(ErrorConstants.EMAIL_ALREADY_USED_TYPE, "Email already in use!", "userManagement", "emailExists");
    }
}
