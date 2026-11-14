package io.github.michdo93.openhab;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous variant of {@link ThingTypes}: every method runs in the background and
 * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).
 */
public class AsyncThingTypes {

    private final ThingTypes sync;
    private final OpenHABClient client;

    public AsyncThingTypes(OpenHABClient client) {
        this.client = client;
        this.sync = new ThingTypes(client);
    }

    /** See {@link ThingTypes#getThingTypes}. */
    public CompletableFuture<Object> getThingTypes(String bindingID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingTypes(bindingID, language), Background.EXECUTOR);
    }

    /** See {@link ThingTypes#getThingTypes}. */
    public CompletableFuture<Object> getThingTypes() {
        return CompletableFuture.supplyAsync(() -> sync.getThingTypes(), Background.EXECUTOR);
    }

    /** See {@link ThingTypes#getThingTypes}. */
    public CompletableFuture<Object> getThingTypes(String bindingID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingTypes(bindingID), Background.EXECUTOR);
    }

    /** See {@link ThingTypes#getThingTypes}. */
    public CompletableFuture<Object> getThingTypes(Map<String, ?> options) {
        return CompletableFuture.supplyAsync(() -> sync.getThingTypes(options), Background.EXECUTOR);
    }

    /** See {@link ThingTypes#getThingType}. */
    public CompletableFuture<Object> getThingType(String thingTypeUID, String language) {
        return CompletableFuture.supplyAsync(() -> sync.getThingType(thingTypeUID, language), Background.EXECUTOR);
    }

    /** See {@link ThingTypes#getThingType}. */
    public CompletableFuture<Object> getThingType(String thingTypeUID) {
        return CompletableFuture.supplyAsync(() -> sync.getThingType(thingTypeUID), Background.EXECUTOR);
    }
}
