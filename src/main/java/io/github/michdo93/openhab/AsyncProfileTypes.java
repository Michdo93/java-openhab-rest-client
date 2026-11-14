package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ProfileTypes}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncProfileTypes {

    private final ProfileTypes sync;
    private final OpenHABClient client;

    public AsyncProfileTypes(OpenHABClient client) {
        this.client = client;
        this.sync = new ProfileTypes(client);
    }

    /** See {@link ProfileTypes#getProfileTypes}. */
    public CompletableFuture<Object> getProfileTypes(String channelTypeUID, String itemType, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getProfileTypes(channelTypeUID, itemType, language), Background.EXECUTOR);
    }

    /** See {@link ProfileTypes#getProfileTypes}. */
    public CompletableFuture<Object> getProfileTypes() {
        return CompletableFuture.supplyAsync(() -> sync.getProfileTypes(), Background.EXECUTOR);
    }

    /** See {@link ProfileTypes#getProfileTypes}. */
    public CompletableFuture<Object> getProfileTypes(String channelTypeUID) {
        return CompletableFuture.supplyAsync(() -> sync.getProfileTypes(channelTypeUID), Background.EXECUTOR);
    }

    /** See {@link ProfileTypes#getProfileTypes}. */
    public CompletableFuture<Object> getProfileTypes(String channelTypeUID, String itemType) {
        return CompletableFuture.supplyAsync(() -> sync.getProfileTypes(channelTypeUID, itemType), Background.EXECUTOR);
    }

    /** See {@link ProfileTypes#getProfileTypes}. */
    public CompletableFuture<Object> getProfileTypes(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getProfileTypes(options), Background.EXECUTOR);
    }
}
