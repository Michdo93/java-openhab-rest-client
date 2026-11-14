package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link LinkEvents}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncLinkEvents {

    private final LinkEvents sync;
    private final OpenHABClient client;

    public AsyncLinkEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new LinkEvents(client);
    }

    /** See {@link LinkEvents#ItemChannelLinkAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkAddedEvent(String itemName, String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkAddedEvent(itemName, channelUID), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkAddedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkAddedEvent(), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkAddedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkAddedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkAddedEvent(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkAddedEvent(options), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkRemovedEvent(String itemName, String channelUID) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkRemovedEvent(itemName, channelUID), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkRemovedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkRemovedEvent(), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkRemovedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkRemovedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link LinkEvents#ItemChannelLinkRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemChannelLinkRemovedEvent(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.ItemChannelLinkRemovedEvent(options), Background.EXECUTOR);
    }
}
