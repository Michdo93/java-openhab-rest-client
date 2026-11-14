package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Actions}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncActions {

    private final Actions sync;
    private final OpenHABClient client;

    public AsyncActions(OpenHABClient client) {
        this.client = client;
        this.sync = new Actions(client);
    }

    /** See {@link Actions#getActions}. */
    public CompletableFuture<Object> getActions(String thingUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getActions(thingUID, language), Background.EXECUTOR);
    }

    /** See {@link Actions#getActions}. */
    public CompletableFuture<Object> getActions(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.getActions(thingUID), Background.EXECUTOR);
    }

    /** See {@link Actions#executeAction}. */
    public CompletableFuture<Object> executeAction(String thingUID, String actionUID, Map<String, Object> actionInputs, String language) {
        return CompletableFuture.supplyAsync(() -> sync.executeAction(thingUID, actionUID, actionInputs, language), Background.EXECUTOR);
    }

    /** See {@link Actions#executeAction}. */
    public CompletableFuture<Object> executeAction(String thingUID, String actionUID, Map<String, Object> actionInputs) {
        return CompletableFuture.supplyAsync(() -> sync.executeAction(thingUID, actionUID, actionInputs), Background.EXECUTOR);
    }
}
