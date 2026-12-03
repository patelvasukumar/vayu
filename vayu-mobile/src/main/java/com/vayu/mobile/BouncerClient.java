/*
 * BouncerClient.java
 * Connects to the bouncer RESTful API with basic authentication.
 */

package com.vayu.mobile;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

final class BouncerClient {

    private static final int TIMEOUT_MILLIS = 5000;

    private final String serverUrl;
    private final String bouncersUrl;
    private final String authorization;
    private final String username;

    /**
     * Creates the client for the given server and user.
     */
    BouncerClient(String serverUrl, String username, String password) {
        String base = serverUrl.trim();
        while (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        this.serverUrl = base;
        this.bouncersUrl = base + "/resources/bouncers";
        this.username = username;
        String pair = username + ":" + password;
        this.authorization = "Basic " + Base64.getEncoder().encodeToString(pair.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Returns the user name of the client.
     */
    String username() {
        return username;
    }

    /**
     * Gets the list of bouncers from the API. Throws an error if the request fails.
     */
    List<BouncerInfo> fetchBouncers() throws IOException {
        HttpURLConnection connection;
        try {
            connection = (HttpURLConnection) URI.create(bouncersUrl).toURL().openConnection();
        } catch (IllegalArgumentException e) {
            throw new ApiException(0, "That server URL is not valid.");
        }
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");
        connection.setRequestProperty("Authorization", authorization);
        connection.setConnectTimeout(TIMEOUT_MILLIS);
        connection.setReadTimeout(TIMEOUT_MILLIS);
        connection.setUseCaches(false);
        try {
            int status;
            try {
                status = connection.getResponseCode();
            } catch (IOException e) {
                throw new ApiException(0, "Cannot reach " + serverUrl + ". Is GlassFish running?");
            }
            if (status != HttpURLConnection.HTTP_OK) {
                throw ApiException.forStatus(status);
            }
            String contentType = connection.getContentType();
            if (contentType == null || !contentType.contains("json")) {
                throw new ApiException(status, "The server did not answer with JSON. Is it using basic authentication?");
            }
            try (InputStream body = connection.getInputStream()) {
                return BouncerJson.parseList(new String(body.readAllBytes(), StandardCharsets.UTF_8));
            } catch (IllegalArgumentException e) {
                throw new ApiException(status, e.getMessage());
            }
        } finally {
            connection.disconnect();
        }
    }
}
