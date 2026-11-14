package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ChannelTypes}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncChannelTypes {

    private final ChannelTypes sync;
    private final OpenHABClient client;

    public AsyncChannelTypes(OpenHABClient client) {
        this.client = client;
        this.sync = new ChannelTypes(client);
    }

    /** See {@link ChannelTypes#getChannelTypes}. */
    public CompletableFuture<Object> getChannelTypes(String prefixes, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getChannelTypes(prefixes, language), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getChannelTypes}. */
    public CompletableFuture<Object> getChannelTypes() {
        return CompletableFuture.supplyAsync(() -> sync.getChannelTypes(), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getChannelTypes}. */
    public CompletableFuture<Object> getChannelTypes(String prefixes) {
        return CompletableFuture.supplyAsync(() -> sync.getChannelTypes(prefixes), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getChannelTypes}. */
    public CompletableFuture<Object> getChannelTypes(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getChannelTypes(options), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getChannelType}. */
    public CompletableFuture<Object> getChannelType(String channelTypeUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getChannelType(channelTypeUID, language), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getChannelType}. */
    public CompletableFuture<Object> getChannelType(String channelTypeUID) {
        return CompletableFuture.supplyAsync(() -> sync.getChannelType(channelTypeUID), Background.EXECUTOR);
    }

    /** See {@link ChannelTypes#getLinkableItemTypes}. */
    public CompletableFuture<Object> getLinkableItemTypes(String channelTypeUID) {
        return CompletableFuture.supplyAsync(() -> sync.getLinkableItemTypes(channelTypeUID), Background.EXECUTOR);
    }
}
