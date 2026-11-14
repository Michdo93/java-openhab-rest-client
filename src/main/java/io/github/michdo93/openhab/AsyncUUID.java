package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link UUID}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncUUID {

    private final UUID sync;
    private final OpenHABClient client;

    public AsyncUUID(OpenHABClient client) {
        this.client = client;
        this.sync = new UUID(client);
    }

    /** See {@link UUID#getUUID}. */
    public CompletableFuture<Object> getUUID() {
        return CompletableFuture.supplyAsync(() -> sync.getUUID(), Background.EXECUTOR);
    }
}
