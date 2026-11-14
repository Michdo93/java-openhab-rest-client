package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ThingEvents}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncThingEvents {

    private final ThingEvents sync;
    private final OpenHABClient client;

    public AsyncThingEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new ThingEvents(client);
    }

    /** See {@link ThingEvents#ThingAddedEvent}. */
    public CompletableFuture<SSEConnection> ThingAddedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ThingAddedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingAddedEvent}. */
    public CompletableFuture<SSEConnection> ThingAddedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ThingAddedEvent(), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingRemovedEvent}. */
    public CompletableFuture<SSEConnection> ThingRemovedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ThingRemovedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingRemovedEvent}. */
    public CompletableFuture<SSEConnection> ThingRemovedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ThingRemovedEvent(), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingUpdatedEvent}. */
    public CompletableFuture<SSEConnection> ThingUpdatedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ThingUpdatedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingUpdatedEvent}. */
    public CompletableFuture<SSEConnection> ThingUpdatedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ThingUpdatedEvent(), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingStatusInfoEvent}. */
    public CompletableFuture<SSEConnection> ThingStatusInfoEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ThingStatusInfoEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingStatusInfoEvent}. */
    public CompletableFuture<SSEConnection> ThingStatusInfoEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ThingStatusInfoEvent(), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingStatusInfoChangedEvent}. */
    public CompletableFuture<SSEConnection> ThingStatusInfoChangedEvent(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ThingStatusInfoChangedEvent(thingUID), Background.EXECUTOR);
    }

    /** See {@link ThingEvents#ThingStatusInfoChangedEvent}. */
    public CompletableFuture<SSEConnection> ThingStatusInfoChangedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ThingStatusInfoChangedEvent(), Background.EXECUTOR);
    }
}
