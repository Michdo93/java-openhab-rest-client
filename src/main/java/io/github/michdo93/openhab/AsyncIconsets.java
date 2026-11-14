package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Iconsets}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncIconsets {

    private final Iconsets sync;
    private final OpenHABClient client;

    public AsyncIconsets(OpenHABClient client) {
        this.client = client;
        this.sync = new Iconsets(client);
    }

    /** See {@link Iconsets#getIconsets}. */
    public CompletableFuture<Object> getIconsets(String language) {
        return CompletableFuture.supplyAsync(() -> sync.getIconsets(language), Background.EXECUTOR);
    }

    /** See {@link Iconsets#getIconsets}. */
    public CompletableFuture<Object> getIconsets() {
        return CompletableFuture.supplyAsync(() -> sync.getIconsets(), Background.EXECUTOR);
    }
}
