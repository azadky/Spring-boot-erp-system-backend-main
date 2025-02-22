package org.kilicmarble.erp.web.rest.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.ResponseStatus;
import tech.jhipster.web.rest.errors.ProblemDetailWithCause;

import java.net.URI;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PasswordDoesnotMatchException extends ErrorResponseException {

    private static final long serialVersionUID = 1L;

    public PasswordDoesnotMatchException() {
        super(
                HttpStatus.BAD_REQUEST,
                ProblemDetailWithCause.ProblemDetailWithCauseBuilder.instance()
                        .withStatus(HttpStatus.BAD_REQUEST.value())
                        .withType(ErrorConstants.INVALID_PASSWORD_TYPE)
                        .withTitle("Password do not match ! ")
                        .build(),
                null
        );
    }
}
