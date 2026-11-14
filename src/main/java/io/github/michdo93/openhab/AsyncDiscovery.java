package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Discovery}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncDiscovery {

    private final Discovery sync;
    private final OpenHABClient client;

    public AsyncDiscovery(OpenHABClient client) {
        this.client = client;
        this.sync = new Discovery(client);
    }

    /** See {@link Discovery#getDiscoveryBindings}. */
    public CompletableFuture<Object> getDiscoveryBindings() {
        return CompletableFuture.supplyAsync(() -> sync.getDiscoveryBindings(), Background.EXECUTOR);
    }

    /** See {@link Discovery#getBindingInfo}. */
    public CompletableFuture<Object> getBindingInfo(String bindingID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getBindingInfo(bindingID, language), Background.EXECUTOR);
    }

    /** See {@link Discovery#getBindingInfo}. */
    public CompletableFuture<Object> getBindingInfo(String bindingID) {
        return CompletableFuture.supplyAsync(() -> sync.getBindingInfo(bindingID), Background.EXECUTOR);
    }

    /** See {@link Discovery#startBindingScan}. */
    public CompletableFuture<Object> startBindingScan(String bindingID, String input) {
        return CompletableFuture.supplyAsync(() -> sync.startBindingScan(bindingID, input), Background.EXECUTOR);
    }

    /** See {@link Discovery#startBindingScan}. */
    public CompletableFuture<Object> startBindingScan(String bindingID) {
        return CompletableFuture.supplyAsync(() -> sync.startBindingScan(bindingID), Background.EXECUTOR);
    }
}
