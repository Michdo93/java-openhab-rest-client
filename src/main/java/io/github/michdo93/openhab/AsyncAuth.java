package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Auth}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncAuth {

    private final Auth sync;
    private final OpenHABClient client;

    public AsyncAuth(OpenHABClient client) {
        this.client = client;
        this.sync = new Auth(client);
    }

    /** See {@link Auth#getAPITokens}. */
    public CompletableFuture<Object> getAPITokens() {
        return CompletableFuture.supplyAsync(() -> sync.getAPITokens(), Background.EXECUTOR);
    }

    /** See {@link Auth#revokeAPIToken}. */
    public CompletableFuture<Object> revokeAPIToken(String tokenName) {
        return CompletableFuture.supplyAsync(() -> sync.revokeAPIToken(tokenName), Background.EXECUTOR);
    }

    /** See {@link Auth#logout}. */
    public CompletableFuture<Object> logout(String refreshToken, String sessionID) {
        return CompletableFuture.supplyAsync(() -> sync.logout(refreshToken, sessionID), Background.EXECUTOR);
    }

    /** See {@link Auth#getSessions}. */
    public CompletableFuture<Object> getSessions() {
        return CompletableFuture.supplyAsync(() -> sync.getSessions(), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID, String refreshToken, String codeVerifier) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType, code, redirectURI, clientID, refreshToken, codeVerifier), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken() {
        return CompletableFuture.supplyAsync(() -> sync.getToken(), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType, String code) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType, code), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType, String code, String redirectURI) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType, code, redirectURI), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType, code, redirectURI, clientID), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Boolean useCookie, String grantType, String code, String redirectURI, String clientID, String refreshToken) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(useCookie, grantType, code, redirectURI, clientID, refreshToken), Background.EXECUTOR);
    }

    /** See {@link Auth#getToken}. */
    public CompletableFuture<Object> getToken(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getToken(options), Background.EXECUTOR);
    }
}
