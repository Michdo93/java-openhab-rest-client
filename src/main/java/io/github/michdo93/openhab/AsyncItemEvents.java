package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ItemEvents}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncItemEvents {

    private final ItemEvents sync;
    private final OpenHABClient client;

    public AsyncItemEvents(OpenHABClient client) {
        this.client = client;
        this.sync = new ItemEvents(client);
    }

    /** See {@link ItemEvents#ItemEvent}. */
    public CompletableFuture<SSEConnection> ItemEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemAddedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemAddedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemAddedEvent}. */
    public CompletableFuture<SSEConnection> ItemAddedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemAddedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemRemovedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemRemovedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemRemovedEvent}. */
    public CompletableFuture<SSEConnection> ItemRemovedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemRemovedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemUpdatedEvent}. */
    public CompletableFuture<SSEConnection> ItemUpdatedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemUpdatedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemUpdatedEvent}. */
    public CompletableFuture<SSEConnection> ItemUpdatedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemUpdatedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemCommandEvent}. */
    public CompletableFuture<SSEConnection> ItemCommandEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemCommandEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemCommandEvent}. */
    public CompletableFuture<SSEConnection> ItemCommandEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemCommandEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStateEvent}. */
    public CompletableFuture<SSEConnection> ItemStateEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemStateEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStateEvent}. */
    public CompletableFuture<SSEConnection> ItemStateEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemStateEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStatePredictedEvent}. */
    public CompletableFuture<SSEConnection> ItemStatePredictedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemStatePredictedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStatePredictedEvent}. */
    public CompletableFuture<SSEConnection> ItemStatePredictedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemStatePredictedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> ItemStateChangedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.ItemStateChangedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#ItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> ItemStateChangedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.ItemStateChangedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#GroupItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> GroupItemStateChangedEvent(String itemName, String memberName) {
        return CompletableFuture.supplyAsync(() -> sync.GroupItemStateChangedEvent(itemName, memberName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#GroupItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> GroupItemStateChangedEvent() {
        return CompletableFuture.supplyAsync(() -> sync.GroupItemStateChangedEvent(), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#GroupItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> GroupItemStateChangedEvent(String itemName) {
        return CompletableFuture.supplyAsync(() -> sync.GroupItemStateChangedEvent(itemName), Background.EXECUTOR);
    }

    /** See {@link ItemEvents#GroupItemStateChangedEvent}. */
    public CompletableFuture<SSEConnection> GroupItemStateChangedEvent(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.GroupItemStateChangedEvent(options), Background.EXECUTOR);
    }
}
