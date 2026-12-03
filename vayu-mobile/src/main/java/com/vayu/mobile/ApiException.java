/*
 * ApiException.java
 * Error thrown when the bouncer API cannot be reached or gives an error.
 */

package com.vayu.mobile;

import java.io.IOException;

final class ApiException extends IOException {

    private static final long serialVersionUID = 1L;

    private final int status;

    /**
     * Creates the error with an HTTP status and a message.
     */
    ApiException(int status, String message) {
        super(message);
        this.status = status;
    }

    /**
     * Returns the HTTP status of the error.
     */
    int status() {
        return status;
    }

    /**
     * Returns true if the user name or password is wrong or the user has no access.
     */
    boolean isAccessProblem() {
        return status == 401 || status == 403;
    }

    /**
     * Creates an error with an easy message for the given HTTP status.
     */
    static ApiException forStatus(int status) {
        switch (status) {
            case 401:
                return new ApiException(status, "Wrong username or password.");
            case 403:
                return new ApiException(status, "This account cannot use the API. It must be in APIGroup or AdmGroup.");
            case 404:
                return new ApiException(status, "No bouncer API at that address. Check the server URL.");
            default:
                return new ApiException(status, "The server answered with HTTP " + status + ".");
        }
    }
}
