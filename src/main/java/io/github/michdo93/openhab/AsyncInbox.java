package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link Inbox}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncInbox {

    private final Inbox sync;
    private final OpenHABClient client;

    public AsyncInbox(OpenHABClient client) {
        this.client = client;
        this.sync = new Inbox(client);
    }

    /** See {@link Inbox#getDiscoveredThings}. */
    public CompletableFuture<Object> getDiscoveredThings(Boolean includeIgnored) {
        return CompletableFuture.supplyAsync(() -> sync.getDiscoveredThings(includeIgnored), Background.EXECUTOR);
    }

    /** See {@link Inbox#getDiscoveredThings}. */
    public CompletableFuture<Object> getDiscoveredThings() {
        return CompletableFuture.supplyAsync(() -> sync.getDiscoveredThings(), Background.EXECUTOR);
    }

    /** See {@link Inbox#removeDiscoveryResult}. */
    public CompletableFuture<Object> removeDiscoveryResult(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.removeDiscoveryResult(thingUID), Background.EXECUTOR);
    }

    /** See {@link Inbox#approveDiscoveryResult}. */
    public CompletableFuture<Object> approveDiscoveryResult(String thingUID, String thingLabel, String newThingID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.approveDiscoveryResult(thingUID, thingLabel, newThingID, language), Background.EXECUTOR);
    }

    /** See {@link Inbox#approveDiscoveryResult}. */
    public CompletableFuture<Object> approveDiscoveryResult(String thingUID, String thingLabel) {
        return CompletableFuture.supplyAsync(() -> sync.approveDiscoveryResult(thingUID, thingLabel), Background.EXECUTOR);
    }

    /** See {@link Inbox#approveDiscoveryResult}. */
    public CompletableFuture<Object> approveDiscoveryResult(String thingUID, String thingLabel, String newThingID) {
        return CompletableFuture.supplyAsync(() -> sync.approveDiscoveryResult(thingUID, thingLabel, newThingID), Background.EXECUTOR);
    }

    /** See {@link Inbox#approveDiscoveryResult}. */
    public CompletableFuture<Object> approveDiscoveryResult(String thingUID, String thingLabel, Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.approveDiscoveryResult(thingUID, thingLabel, options), Background.EXECUTOR);
    }

    /** See {@link Inbox#ignoreDiscoveryResult}. */
    public CompletableFuture<Object> ignoreDiscoveryResult(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.ignoreDiscoveryResult(thingUID), Background.EXECUTOR);
    }

    /** See {@link Inbox#unignoreDiscoveryResult}. */
    public CompletableFuture<Object> unignoreDiscoveryResult(String thingUID) {
        return CompletableFuture.supplyAsync(() -> sync.unignoreDiscoveryResult(thingUID), Background.EXECUTOR);
    }
}
