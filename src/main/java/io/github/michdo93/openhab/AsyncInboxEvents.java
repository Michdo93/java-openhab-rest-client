package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link InboxEvents}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncInboxEvents {

    private final InboxEvents sync;
    private final OpenHABClient client;

    public AsyncInboxEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new InboxEvents(client);
    }

    /** See {@link InboxEvents#InboxAddedEvent}. */
    public CompletableFuture<SSEConnection> InboxAddedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.InboxAddedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link InboxEvents#InboxAddedEvent}. */
    public CompletableFuture<SSEConnection> InboxAddedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.InboxAddedEvent(), Background.EXECUTOR);
    }

    /** See {@link InboxEvents#InboxRemovedEvent}. */
    public CompletableFuture<SSEConnection> InboxRemovedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.InboxRemovedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link InboxEvents#InboxRemovedEvent}. */
    public CompletableFuture<SSEConnection> InboxRemovedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.InboxRemovedEvent(), Background.EXECUTOR);
    }

    /** See {@link InboxEvents#InboxUpdatedEvent}. */
    public CompletableFuture<SSEConnection> InboxUpdatedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.InboxUpdatedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link InboxEvents#InboxUpdatedEvent}. */
    public CompletableFuture<SSEConnection> InboxUpdatedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.InboxUpdatedEvent(), Background.EXECUTOR);
    }
}
