package org.kilicmarble.erp.web.rest.auth;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JWTToken {

    private String idToken;

    public JWTToken(String idToken) {
        this.idToken = idToken;
    }

    public JWTToken() {
    }

    @JsonProperty("id_token")
    public String getIdToken() {
        return idToken;
    }

    public void setIdToken(String idToken) {
        this.idToken = idToken;
    }
}
