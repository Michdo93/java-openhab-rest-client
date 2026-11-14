package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Events}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncEvents {

    private final Events sync;
    private final OpenHABClient client;

    public AsyncEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new Events(client);
    }

    /** See {@link Events#getEvents}. */
    public CompletableFuture<SSEConnection> getEvents(String topics) {
        return CompletableFuture.supplyAsync(() -> sync.getEvents(topics), Background.EXECUTOR);
    }

    /** See {@link Events#getEvents}. */
    public CompletableFuture<SSEConnection> getEvents() {
        return CompletableFuture.supplyAsync(() -> sync.getEvents(), Background.EXECUTOR);
    }

    /** See {@link Events#initiateStateTracker}. */
    public CompletableFuture<SSEConnection> initiateStateTracker() {
        return CompletableFuture.supplyAsync(() -> sync.initiateStateTracker(), Background.EXECUTOR);
    }

    /** See {@link Events#updateSSEConnectionItems}. */
    public CompletableFuture<Object> updateSSEConnectionItems(String connectionID, List<?> items) {
        return CompletableFuture.supplyAsync(() -> sync.updateSSEConnectionItems(connectionID, items), Background.EXECUTOR);
    }
}
