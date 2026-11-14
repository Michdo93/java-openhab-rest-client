package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ConfigDescriptions}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncConfigDescriptions {

    private final ConfigDescriptions sync;
    private final OpenHABClient client;

    public AsyncConfigDescriptions(OpenHABClient client) {
        this.client = client;
        this.sync = new ConfigDescriptions(client);
    }

    /** See {@link ConfigDescriptions#getConfigDescriptions}. */
    public CompletableFuture<Object> getConfigDescriptions(String scheme, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescriptions(scheme, language), Background.EXECUTOR);
    }

    /** See {@link ConfigDescriptions#getConfigDescriptions}. */
    public CompletableFuture<Object> getConfigDescriptions() {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescriptions(), Background.EXECUTOR);
    }

    /** See {@link ConfigDescriptions#getConfigDescriptions}. */
    public CompletableFuture<Object> getConfigDescriptions(String scheme) {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescriptions(scheme), Background.EXECUTOR);
    }

    /** See {@link ConfigDescriptions#getConfigDescriptions}. */
    public CompletableFuture<Object> getConfigDescriptions(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescriptions(options), Background.EXECUTOR);
    }

    /** See {@link ConfigDescriptions#getConfigDescription}. */
    public CompletableFuture<Object> getConfigDescription(String uri, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescription(uri, language), Background.EXECUTOR);
    }

    /** See {@link ConfigDescriptions#getConfigDescription}. */
    public CompletableFuture<Object> getConfigDescription(String uri) {
        return CompletableFuture.supplyAsync(() -> sync.getConfigDescription(uri), Background.EXECUTOR);
    }
}
